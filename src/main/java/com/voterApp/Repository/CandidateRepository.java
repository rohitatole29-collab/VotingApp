package com.voterApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voterApp.Model.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
	List<Candidate> findAllByOrderByVoteCountDesc();
}
