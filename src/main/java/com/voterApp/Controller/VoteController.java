package com.voterApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voterApp.DTO.VoteDTO;
import com.voterApp.DTO.VoteRequestDTO;
import com.voterApp.Model.Vote;
import com.voterApp.Service.VoteSrvice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class VoteController {

	private VoteSrvice srvice;

	@Autowired
	public VoteController(VoteSrvice srvice) {
		super();
		this.srvice = srvice;
	}

	@PostMapping("/cast")
	public ResponseEntity<VoteDTO> castVote(@RequestBody @Valid VoteRequestDTO dto) {
		Vote vote = srvice.catVote(dto.getVoterId(), dto.getCandidateId());
		VoteDTO voteDTO = new VoteDTO("Vote casted successfully", true, vote.getVoterId(), vote.getCandidateId());
		return new ResponseEntity<>(voteDTO, HttpStatus.CREATED);

	}

	@GetMapping
	public ResponseEntity<List<Vote>> allVotes() {

		List<Vote> voteList = srvice.allVotes();
		return new ResponseEntity<List<Vote>>(voteList, HttpStatus.OK);
	}

}
