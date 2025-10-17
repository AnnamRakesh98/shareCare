package com.sharecare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON response
public class ResponseDTOforAll {
    private boolean success; // Fixed typo in "sucess"
    private Object data;
    private String message;
    private int status; // Removed the non-breaking space
}
