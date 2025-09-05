package com.example.votingreview.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Poll option entity representing a selectable answer.
 */
@Entity
@Table(name = "options")
public class PollOption {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "poll_id", nullable = false)
	private Poll poll;

	@NotBlank
	@Column(name = "text", nullable = false)
	private String text;

	@Column(name = "vote_count", nullable = false)
	private Integer voteCount = 0;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Poll getPoll() { return poll; }
	public void setPoll(Poll poll) { this.poll = poll; }
	public String getText() { return text; }
	public void setText(String text) { this.text = text; }
	public Integer getVoteCount() { return voteCount; }
	public void setVoteCount(Integer voteCount) { this.voteCount = voteCount; }
} 