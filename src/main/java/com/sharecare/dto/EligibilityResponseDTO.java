package com.sharecare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EligibilityResponseDTO {
    private boolean eligible;
    private String message;
    private int status;
}
