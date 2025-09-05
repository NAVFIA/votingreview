package com.example.votingreview.service;

import com.example.votingreview.model.Poll;
import com.example.votingreview.model.PollOption;
import com.example.votingreview.model.User;
import com.example.votingreview.model.Vote;
import com.example.votingreview.repository.PollOptionRepository;
import com.example.votingreview.repository.PollRepository;
import com.example.votingreview.repository.UserRepository;
import com.example.votingreview.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service for vote business logic.
 */
@Service
public class VoteService {
	private final VoteRepository voteRepository;
	private final PollRepository pollRepository;
	private final PollOptionRepository optionRepository;
	private final UserRepository userRepository;

	public VoteService(VoteRepository voteRepository, PollRepository pollRepository, PollOptionRepository optionRepository, UserRepository userRepository) {
		this.voteRepository = voteRepository;
		this.pollRepository = pollRepository;
		this.optionRepository = optionRepository;
		this.userRepository = userRepository;
	}

	public List<Vote> findAll() { return voteRepository.findAll(); }
	public Optional<Vote> findById(Long id) { return voteRepository.findById(id); }
	public List<Vote> findByPoll(Long pollId) { return voteRepository.findByPollId(pollId); }
	public List<Vote> findByVoter(Long voterId) { return voteRepository.findByVoterId(voterId); }

	@Transactional
	public Optional<Vote> create(Long pollId, Long optionId, Long voterId) {
		if (voteRepository.existsByPollIdAndVoterId(pollId, voterId)) {
			return Optional.empty();
		}
		Optional<Poll> poll = pollRepository.findById(pollId);
		Optional<PollOption> option = optionRepository.findById(optionId);
		Optional<User> voter = userRepository.findById(voterId);
		if (poll.isEmpty() || option.isEmpty() || voter.isEmpty()) {
			return Optional.empty();
		}
		if (!option.get().getPoll().getId().equals(pollId)) {
			return Optional.empty();
		}
		Vote vote = new Vote();
		vote.setPoll(poll.get());
		vote.setOption(option.get());
		vote.setVoter(voter.get());
		Vote saved = voteRepository.save(vote);
		// increment option vote count
		PollOption opt = option.get();
		opt.setVoteCount(opt.getVoteCount() + 1);
		optionRepository.save(opt);
		return Optional.of(saved);
	}

	@Transactional
	public Optional<Vote> update(Long id, Long newOptionId) {
		return voteRepository.findById(id).flatMap(existing -> {
			Optional<PollOption> newOption = optionRepository.findById(newOptionId);
			if (newOption.isEmpty()) return Optional.empty();
			// decrement old option
			PollOption oldOption = existing.getOption();
			oldOption.setVoteCount(Math.max(0, oldOption.getVoteCount() - 1));
			optionRepository.save(oldOption);
			// increment new option
			PollOption opt = newOption.get();
			if (!opt.getPoll().getId().equals(existing.getPoll().getId())) {
				return Optional.empty();
			}
			existing.setOption(opt);
			Vote saved = voteRepository.save(existing);
			opt.setVoteCount(opt.getVoteCount() + 1);
			optionRepository.save(opt);
			return Optional.of(saved);
		});
	}

	@Transactional
	public void delete(Long id) {
		voteRepository.findById(id).ifPresent(v -> {
			PollOption opt = v.getOption();
			opt.setVoteCount(Math.max(0, opt.getVoteCount() - 1));
			optionRepository.save(opt);
			voteRepository.deleteById(id);
		});
	}
} 