package com.voterApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voterApp.Model.Voter;

public interface VoterRepository extends JpaRepository<Voter, Long> {
	public boolean existByEmail(String email);
}
