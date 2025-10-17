package com.sharecare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminApiLoginResponseDTO {
	private boolean success;
//    private Object data;
    private String message;
    private int status;
	
}
