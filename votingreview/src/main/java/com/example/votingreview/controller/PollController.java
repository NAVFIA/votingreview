package com.example.votingreview.controller;

import com.example.votingreview.model.Poll;
import com.example.votingreview.service.PollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller for polls.
 */
@RestController
@RequestMapping("/api/polls")
public class PollController {
	private final PollService pollService;

	public PollController(PollService pollService) {
		this.pollService = pollService;
	}

	@GetMapping
	public List<Poll> getAll() { return pollService.findAll(); }

	@GetMapping("/public")
	public List<Poll> getPublic() { return pollService.findPublic(); }

	@GetMapping("/creator/{creatorId}")
	public List<Poll> getByCreator(@PathVariable Long creatorId) { return pollService.findByCreator(creatorId); }

	@GetMapping("/{id}")
	public ResponseEntity<Poll> getById(@PathVariable Long id) {
		return pollService.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Poll> create(@RequestParam Long creatorId, @RequestBody Poll poll) {
		return pollService.create(creatorId, poll)
				.map(created -> ResponseEntity.created(URI.create("/api/polls/" + created.getId())).body(created))
				.orElse(ResponseEntity.badRequest().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Poll> update(@PathVariable Long id, @RequestBody Poll poll) {
		return pollService.update(id, poll)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		pollService.delete(id);
		return ResponseEntity.noContent().build();
	}
} 