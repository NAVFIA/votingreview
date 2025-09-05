package com.example.votingreview.repository;

import com.example.votingreview.model.PollOption;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for PollOption entity.
 */
public interface PollOptionRepository extends JpaRepository<PollOption, Long> {
	List<PollOption> findByPollId(Long pollId);
} 