package com.example.votingreview.repository;

import com.example.votingreview.model.Poll;
import com.example.votingreview.model.Privacy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for Poll entity.
 */
public interface PollRepository extends JpaRepository<Poll, Long> {
	List<Poll> findByPrivacy(Privacy privacy);
	List<Poll> findByCreatorId(Long creatorId);
} 