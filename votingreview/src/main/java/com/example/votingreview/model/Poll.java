package com.example.votingreview.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Poll entity representing a voting poll.
 */
@Entity
@Table(name = "polls")
public class Poll {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "creator_id", nullable = false)
	private User creator;

	@NotBlank
	@Column(columnDefinition = "TEXT")
	private String question;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Privacy privacy;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PollStatus status;

	@Column(name = "created_at", nullable = false)
	private OffsetDateTime createdAt = OffsetDateTime.now();

	@OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<PollOption> options = new ArrayList<>();

	@OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Vote> votes = new ArrayList<>();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public User getCreator() { return creator; }
	public void setCreator(User creator) { this.creator = creator; }
	public String getQuestion() { return question; }
	public void setQuestion(String question) { this.question = question; }
	public Privacy getPrivacy() { return privacy; }
	public void setPrivacy(Privacy privacy) { this.privacy = privacy; }
	public PollStatus getStatus() { return status; }
	public void setStatus(PollStatus status) { this.status = status; }
	public OffsetDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
	public List<PollOption> getOptions() { return options; }
	public void setOptions(List<PollOption> options) { this.options = options; }
	public List<Vote> getVotes() { return votes; }
	public void setVotes(List<Vote> votes) { this.votes = votes; }
} 