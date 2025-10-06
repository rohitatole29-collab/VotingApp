package com.voterApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.voterApp.Exception.ResourceNotFoundException;
import com.voterApp.Exception.VoteNotAllowedException;
import com.voterApp.Model.Candidate;
import com.voterApp.Model.Vote;
import com.voterApp.Model.Voter;
import com.voterApp.Repository.CandidateRepository;
import com.voterApp.Repository.VoteRepository;
import com.voterApp.Repository.VoterRepository;

@Service
public class VoteSrvice {
	private VoteRepository voteRepository;
	private VoterRepository voterRepository;
	private CandidateRepository candidateRepository;

	@Autowired
	public VoteSrvice(VoteRepository voteRepository, VoterRepository voterRepository,
			CandidateRepository candidateRepository) {
		super();
		this.voteRepository = voteRepository;
		this.voterRepository = voterRepository;
		this.candidateRepository = candidateRepository;
	}

	@Transactional
	public Vote catVote(Long voterId, Long candidateId) {
		if (!voteRepository.existsById(voterId)) {
			throw new ResourceNotFoundException("voter not found id" + voterId);
		}
		if (!candidateRepository.existsById(candidateId)) {
			throw new ResourceNotFoundException("candidate  not found id" + candidateId);
		}
		Voter voter = voterRepository.findById(voterId).get();
		if (voter.isHasVoted()) {
			throw new VoteNotAllowedException("voter id" + voterId + " ha already casted");
		}
		Candidate candidate = candidateRepository.findById(candidateId).get();

		Vote vote = new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);

		// voteRepository.save(vote);
		candidate.setVoteCount(candidate.getVoteCount() + 1);
		candidateRepository.save(candidate);
		voter.setHasVoted(true);
		voterRepository.save(voter);
		return vote;
	}

	public List<Vote> allVotes() {
		return voteRepository.findAll();
	}
}
