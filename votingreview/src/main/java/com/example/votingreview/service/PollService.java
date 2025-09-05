package com.example.votingreview.service;

import com.example.votingreview.model.Poll;
import com.example.votingreview.model.Privacy;
import com.example.votingreview.model.User;
import com.example.votingreview.repository.PollRepository;
import com.example.votingreview.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service for poll business logic.
 */
@Service
public class PollService {
	private final PollRepository pollRepository;
	private final UserRepository userRepository;

	public PollService(PollRepository pollRepository, UserRepository userRepository) {
		this.pollRepository = pollRepository;
		this.userRepository = userRepository;
	}

	public List<Poll> findAll() { return pollRepository.findAll(); }

	public Optional<Poll> findById(Long id) { return pollRepository.findById(id); }

	public List<Poll> findPublic() { return pollRepository.findByPrivacy(Privacy.PUBLIC); }

	public List<Poll> findByCreator(Long creatorId) { return pollRepository.findByCreatorId(creatorId); }

	public Optional<Poll> create(Long creatorId, Poll poll) {
		Optional<User> creator = userRepository.findById(creatorId);
		if (creator.isEmpty()) return Optional.empty();
		poll.setCreator(creator.get());
		return Optional.of(pollRepository.save(poll));
	}

	public Optional<Poll> update(Long id, Poll update) {
		return pollRepository.findById(id).map(existing -> {
			existing.setQuestion(update.getQuestion());
			existing.setPrivacy(update.getPrivacy());
			existing.setStatus(update.getStatus());
			return pollRepository.save(existing);
		});
	}

	public void delete(Long id) { pollRepository.deleteById(id); }
} 