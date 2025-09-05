package com.example.votingreview.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Vote entity capturing a user's vote in a poll.
 */
@Entity
@Table(name = "votes", uniqueConstraints = {
		@UniqueConstraint(columnNames = {"poll_id", "voter_id"})
})
public class Vote {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "poll_id", nullable = false)
	private Poll poll;

	@ManyToOne(optional = false)
	@JoinColumn(name = "option_id", nullable = false)
	private PollOption option;

	@ManyToOne(optional = false)
	@JoinColumn(name = "voter_id", nullable = false)
	private User voter;

	@Column(name = "timestamp", nullable = false)
	private OffsetDateTime timestamp = OffsetDateTime.now();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Poll getPoll() { return poll; }
	public void setPoll(Poll poll) { this.poll = poll; }
	public PollOption getOption() { return option; }
	public void setOption(PollOption option) { this.option = option; }
	public User getVoter() { return voter; }
	public void setVoter(User voter) { this.voter = voter; }
	public OffsetDateTime getTimestamp() { return timestamp; }
	public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
} 