package com.voterApp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteDTO {

	private String message;
	private Boolean suceess;
	private Long voterId;
	private Long candidateId;
}
