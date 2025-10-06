package com.voterApp.Model;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Service
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ElectionResult {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = " Election Name  is Required")
	private String electionName;

	private int totalvote;

	@OneToOne
	@JoinColumn(name = "winner_id")
	@JsonIgnore
	private Candidate winner;

	@JsonProperty("winnerId")
	public Long winnerId() {
		return winner != null ? winner.getId() : null;
	}

}
