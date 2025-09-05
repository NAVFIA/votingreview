package com.example.votingreview.service;

import com.example.votingreview.model.Poll;
import com.example.votingreview.model.PollOption;
import com.example.votingreview.repository.PollOptionRepository;
import com.example.votingreview.repository.PollRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service for poll option business logic.
 */
@Service
public class PollOptionService {
	private final PollOptionRepository optionRepository;
	private final PollRepository pollRepository;

	public PollOptionService(PollOptionRepository optionRepository, PollRepository pollRepository) {
		this.optionRepository = optionRepository;
		this.pollRepository = pollRepository;
	}

	public List<PollOption> findAll() { return optionRepository.findAll(); }
	public List<PollOption> findByPoll(Long pollId) { return optionRepository.findByPollId(pollId); }
	public Optional<PollOption> findById(Long id) { return optionRepository.findById(id); }

	public Optional<PollOption> create(Long pollId, PollOption option) {
		return pollRepository.findById(pollId).map(poll -> {
			option.setPoll(poll);
			return optionRepository.save(option);
		});
	}

	public Optional<PollOption> update(Long id, PollOption update) {
		return optionRepository.findById(id).map(existing -> {
			existing.setText(update.getText());
			existing.setVoteCount(update.getVoteCount());
			return optionRepository.save(existing);
		});
	}

	public void delete(Long id) { optionRepository.deleteById(id); }
} 