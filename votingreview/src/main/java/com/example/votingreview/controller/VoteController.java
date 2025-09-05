package com.example.votingreview.controller;

import com.example.votingreview.model.Vote;
import com.example.votingreview.service.VoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller for votes.
 */
@RestController
@RequestMapping("/api/votes")
public class VoteController {
	private final VoteService voteService;

	public VoteController(VoteService voteService) {
		this.voteService = voteService;
	}

	@GetMapping
	public List<Vote> getAll() { return voteService.findAll(); }

	@GetMapping("/{id}")
	public ResponseEntity<Vote> getById(@PathVariable Long id) {
		return voteService.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/poll/{pollId}")
	public List<Vote> getByPoll(@PathVariable Long pollId) { return voteService.findByPoll(pollId); }

	@GetMapping("/voter/{voterId}")
	public List<Vote> getByVoter(@PathVariable Long voterId) { return voteService.findByVoter(voterId); }

	@PostMapping
	public ResponseEntity<Vote> create(@RequestParam Long pollId, @RequestParam Long optionId, @RequestParam Long voterId) {
		return voteService.create(pollId, optionId, voterId)
				.map(created -> ResponseEntity.created(URI.create("/api/votes/" + created.getId())).body(created))
				.orElse(ResponseEntity.badRequest().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Vote> update(@PathVariable Long id, @RequestParam Long optionId) {
		return voteService.update(id, optionId)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.badRequest().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		voteService.delete(id);
		return ResponseEntity.noContent().build();
	}
} 