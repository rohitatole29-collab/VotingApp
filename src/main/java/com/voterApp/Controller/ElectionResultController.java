package com.voterApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voterApp.DTO.ElectionResultRequstDTO;
import com.voterApp.DTO.ElectionResultResponseDto;
import com.voterApp.Model.ElectionResult;
import com.voterApp.Service.ElectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class ElectionResultController {

	private ElectionService service;

	@Autowired
	public ElectionResultController(ElectionService service) {
		super();
		this.service = service;
	}

	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDto> declareResult(
			@RequestBody @Valid ElectionResultRequstDTO requestDTO) {
		ElectionResult result = service.declareResult(requestDTO.getElectionName());
		ElectionResultResponseDto responseDto = new ElectionResultResponseDto();
		responseDto.setElectionName(result.getElectionName());
		responseDto.setTotalVotes(result.getTotalvote());
		responseDto.setWinnerId(result.getWinner().getId());
		responseDto.setWinnerVotes(result.getWinner().getVoteCount());
		return ResponseEntity.ok(responseDto);
	}

	@GetMapping
	public ResponseEntity<List<ElectionResult>> allElectionEwsult() {
		List<ElectionResult> results = service.allresult();
		return ResponseEntity.ok(results);
	}

}
