package com.voterApp.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequestDTO {

	@NotNull(message = "Voter id required")
	Long voterId;

	@NotNull(message = "candidate id required")
	Long candidateId;

}
