package com.voterApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.voterApp.Exception.DuplicateResourceException;
import com.voterApp.Exception.ResourceNotFoundException;
import com.voterApp.Model.Candidate;
import com.voterApp.Model.Vote;
import com.voterApp.Model.Voter;
import com.voterApp.Repository.CandidateRepository;
import com.voterApp.Repository.VoterRepository;

public class VoterService {
	private VoterRepository voterRepository;
	private CandidateRepository candidateRepository;

	@Autowired
	public VoterService(VoterRepository voterRepository, CandidateRepository candidateRepository) {

		this.voterRepository = voterRepository;
		this.candidateRepository = candidateRepository;
	}

	public Voter registerVoter(Voter voter) {
		if (voterRepository.existByEmail(voter.getEmail())) {
			throw new DuplicateResourceException("Voter with Email Id:" + voter.getEmail() + "alraday Exist");
		}
		return voterRepository.save(voter);

	}

	public List<Voter> getAllVoter() {
		return voterRepository.findAll();
	}

	public Voter getVoterById(Long id) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if (voter == null) {
			throw new ResourceNotFoundException("Voter with id" + id + " Not found");
		}
		return voter;
	}

	public Voter updateVoter(Long id, Voter updatedVoter) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if (voter == null) {
			throw new ResourceNotFoundException("Voter with id" + id + " Not found");
		}
		if (updatedVoter.getName() != null) {
			voter.setName(updatedVoter.getName());
		}
		if (updatedVoter.getEmail() != null) {
			voter.setEmail(updatedVoter.getEmail());
		}

		return voterRepository.save(updatedVoter);
	}

	@Transactional
	public void deleteVoter(Long id) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if (voter == null) {
			throw new ResourceNotFoundException("can not delete Voter  with id" + id + "  dose not exist ");
		}

		Vote vote = voter.getVote();
		if (vote != null) {
			Candidate candidate = vote.getCandidate();
			candidate.setVoteCount(candidate.getVoteCount() - 1);
			candidateRepository.save(candidate);
		}
		voterRepository.delete(voter);
	}

}
