package com.voterApp.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ElectionResultRequstDTO {

	@NotBlank(message = "election name Required")
	private String electionName;
}
