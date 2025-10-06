package com.voterApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voterApp.Model.Candidate;

import com.voterApp.Service.CandidateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class CandidateController {

	private CandidateService service;

	@Autowired
	public CandidateController(CandidateService service) {
		super();
		this.service = service;
	}

	@PostMapping("/add")
	public ResponseEntity<Candidate> addCandidate(@RequestBody @Valid Candidate candidate) {
		Candidate savedCandidate = service.addCandidate(candidate);
		return new ResponseEntity<>(savedCandidate, HttpStatus.CREATED); // ✅ recommended

	}

	@GetMapping("/getcandidate/{id}")
	public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
		Candidate candidate = service.getCandidateId(id);
		return new ResponseEntity<>(candidate, HttpStatus.OK);

	}

	@GetMapping
	public ResponseEntity<List<Candidate>> getCandidate() {
		List<Candidate> candidates = service.getAllCandidate();
		return new ResponseEntity<>(candidates, HttpStatus.OK); //
	}

	@PutMapping("update/{id}")
	public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate candidate) {
		Candidate updatecandidate = service.updateCandidate(id, candidate);
		return new ResponseEntity<>(updatecandidate, HttpStatus.OK); //
	}

	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteCandidate(@PathVariable Long id) {
		service.deleteCandidate(id);
		return new ResponseEntity<String>("Candidate is delete  " + id, HttpStatus.OK);
	}
}
