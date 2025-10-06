package com.voterApp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voterApp.Model.ElectionResult;

public interface ElectionResultRepository extends JpaRepository<ElectionResult, Long> {
	Optional<ElectionResult> findByElectionName(String electionName);

}
