package com.sharecare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodDonationQuestionnaireDTO {

//    private String id;
	private int id;
	
    @NotBlank(message = "Question is required")
    private String question;

    @NotEmpty(message = "Options cannot be empty")
    private List<String> options;
}
