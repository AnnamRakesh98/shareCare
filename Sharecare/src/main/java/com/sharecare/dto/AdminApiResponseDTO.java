package com.sharecare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminApiResponseDTO {
	
	private String message;
	private int status;
	
	
}
