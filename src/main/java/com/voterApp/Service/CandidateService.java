package com.voterApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voterApp.Exception.ResourceNotFoundException;
import com.voterApp.Model.Candidate;
import com.voterApp.Model.Vote;
import com.voterApp.Repository.CandidateRepository;

@Service
public class CandidateService {
	private CandidateRepository candidateRepository;

	@Autowired
	public CandidateService(CandidateRepository candidateRepository) {
		this.candidateRepository = candidateRepository;
	}

	public Candidate addCandidate(Candidate candidate) {

		return candidateRepository.save(candidate);

	}

	public List<Candidate> getAllCandidate() {
		return candidateRepository.findAll();
	}

	public Candidate getCandidateId(Long id) {
		Candidate candidate = candidateRepository.findById(id).orElse(null);
		if (candidate == null) {
			throw new ResourceNotFoundException("candidate with id" + id + " not found");
		}
		return candidate;
	}

	public Candidate updateCandidate(Long id, Candidate updatecandidate) {
		Candidate candidate = getCandidateId(id);
		if (updatecandidate.getName() != null) {
			candidate.setName(updatecandidate.getName());
		}
		if (updatecandidate.getParty() != null) {
			candidate.setParty(updatecandidate.getParty());
		}
		return candidateRepository.save(candidate);
	}

	public void deleteCandidate(Long id) {
		Candidate candidate = getCandidateId(id);
		List<Vote> votes = candidate.getVote();
		for (Vote vote : votes) {
			vote.setCandidate(null);
		}
		candidate.getVote().clear();
		candidateRepository.delete(candidate);
	}
}
