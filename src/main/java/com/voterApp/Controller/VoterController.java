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

import com.voterApp.Model.Voter;
import com.voterApp.Service.VoterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class VoterController {
	private VoterService service;

	@Autowired
	public VoterController(VoterService service) {
		super();
		this.service = service;
	}

	@PostMapping("/register")
	public ResponseEntity<Voter> registerVoter(@RequestBody @Valid Voter voter) {
		Voter saveVoter = service.registerVoter(voter);
		return new ResponseEntity<>(saveVoter, HttpStatus.CREATED); // ✅ recommended

	}

	@GetMapping("/getVoter{id}")
	public ResponseEntity<Voter> getVoterById(@PathVariable Long id) {
		Voter voter = service.getVoterById(id);
		return new ResponseEntity<>(voter, HttpStatus.OK); // ✅ recommended
	}

	@GetMapping
	public ResponseEntity<List<Voter>> getAllVoter() {
		List<Voter> voterList = service.getAllVoter();
		return new ResponseEntity<>(voterList, HttpStatus.OK); //
	}

	@PutMapping("/update /{id}")
	public ResponseEntity<Voter> updateVoter(@PathVariable Long id, @RequestBody Voter voter) {
		Voter updateVoter = service.updateVoter(id, voter);
		return new ResponseEntity<Voter>(updateVoter, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteVoter(@PathVariable Long id) {
		service.deleteVoter(id);
		return new ResponseEntity<String>("Voter delete with id " + id, HttpStatus.OK);
	}

}
