package com.voterApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voterApp.Model.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {

}
