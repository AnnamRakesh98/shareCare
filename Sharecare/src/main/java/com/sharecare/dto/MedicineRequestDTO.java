package com.sharecare.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MedicineRequestDTO {

   
    @Size(max = 100, message = "Medicine Name must not exceed 100 characters.")
    private String medicineName;

    @Size(max = 200, message = "Health Condition must not exceed 200 characters.")
    private String healthCondition;

    @Size(max = 300, message = "Description must not exceed 300 characters.")
    private String description;
}
