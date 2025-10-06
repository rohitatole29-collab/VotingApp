package com.voterApp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voterApp.Exception.ResourceNotFoundException;
import com.voterApp.Model.Candidate;
import com.voterApp.Model.ElectionResult;
import com.voterApp.Repository.CandidateRepository;
import com.voterApp.Repository.ElectionResultRepository;
import com.voterApp.Repository.VoteRepository;

@Service
public class ElectionService {
	private ElectionResultRepository electionResultRepository;
	private CandidateRepository candidateRepository;
	private VoteRepository voteRepository;

	@Autowired
	public ElectionService(ElectionResultRepository electionResultRepository, CandidateRepository candidateRepository,
			VoteRepository voteRepository) {
		this.electionResultRepository = electionResultRepository;
		this.candidateRepository = candidateRepository;
		this.voteRepository = voteRepository;
	}

	public ElectionResult declareResult(String electionName) {
		Optional<ElectionResult> existingResult = this.electionResultRepository.findByElectionName(electionName);
		if (existingResult.isPresent()) {
			return existingResult.get();
		}
		if (voteRepository.count() == 0) {
			throw new IllegalStateException("cannot declare the result as no votes have  been");
		}
		List<Candidate> allCandidate = candidateRepository.findAllByOrderByVoteCountDesc();
		if (allCandidate.isEmpty()) {
			throw new ResourceNotFoundException("no candidate available");
		}
		Candidate winner = allCandidate.get(0);

		int totalVotes = 0;
		for (Candidate candidate : allCandidate) {
			totalVotes += candidate.getVoteCount();
		}
		ElectionResult result = new ElectionResult();
		result.setElectionName(electionName);
		result.setWinner(winner);
		result.setTotalvote(totalVotes);

		return electionResultRepository.save(result);
	}

	public List<ElectionResult> allresult() {
		return electionResultRepository.findAll();
	}

}
