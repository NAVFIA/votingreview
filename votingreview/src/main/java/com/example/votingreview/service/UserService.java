package com.example.votingreview.service;

import com.example.votingreview.model.User;
import com.example.votingreview.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service for user business logic.
 */
@Service
public class UserService {
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public List<User> findAll() { return userRepository.findAll(); }

	public Optional<User> findById(Long id) { return userRepository.findById(id); }

	public Optional<User> findByEmail(String email) { return userRepository.findByEmail(email); }

	public User create(User user) {
		user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
		return userRepository.save(user);
	}

	public Optional<User> update(Long id, User update) {
		return userRepository.findById(id).map(existing -> {
			existing.setName(update.getName());
			existing.setEmail(update.getEmail());
			if (update.getPasswordHash() != null && !update.getPasswordHash().isEmpty()) {
				existing.setPasswordHash(passwordEncoder.encode(update.getPasswordHash()));
			}
			existing.setRole(update.getRole());
			return userRepository.save(existing);
		});
	}

	public void delete(Long id) { userRepository.deleteById(id); }
} 