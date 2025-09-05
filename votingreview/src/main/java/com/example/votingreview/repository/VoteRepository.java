package com.example.votingreview.repository;

import com.example.votingreview.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Vote entity.
 */
public interface VoteRepository extends JpaRepository<Vote, Long> {
	List<Vote> findByPollId(Long pollId);
	List<Vote> findByVoterId(Long voterId);
	Optional<Vote> findByPollIdAndVoterId(Long pollId, Long voterId);
	boolean existsByPollIdAndVoterId(Long pollId, Long voterId);
} 