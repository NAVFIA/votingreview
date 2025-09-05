package com.example.votingreview.controller;

import com.example.votingreview.model.PollOption;
import com.example.votingreview.service.PollOptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller for poll options.
 */
@RestController
@RequestMapping("/api/options")
public class PollOptionController {
	private final PollOptionService optionService;

	public PollOptionController(PollOptionService optionService) {
		this.optionService = optionService;
	}

	@GetMapping
	public List<PollOption> getAll() { return optionService.findAll(); }

	@GetMapping("/poll/{pollId}")
	public List<PollOption> getByPoll(@PathVariable Long pollId) { return optionService.findByPoll(pollId); }

	@GetMapping("/{id}")
	public ResponseEntity<PollOption> getById(@PathVariable Long id) {
		return optionService.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<PollOption> create(@RequestParam Long pollId, @RequestBody PollOption option) {
		return optionService.create(pollId, option)
				.map(created -> ResponseEntity.created(URI.create("/api/options/" + created.getId())).body(created))
				.orElse(ResponseEntity.badRequest().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<PollOption> update(@PathVariable Long id, @RequestBody PollOption option) {
		return optionService.update(id, option)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		optionService.delete(id);
		return ResponseEntity.noContent().build();
	}
} 