package com.sharecare.dto;

import org.bson.types.ObjectId;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackReceiverDTO {

	private ObjectId id;

	@NotBlank(message = "Donor ID is required.")
	private String donorId;

	@NotBlank(message = "Receiver ID is required.")
	private String receiverId;

	@Min(value = 1, message = "Rating must be at least 1.")
	@Max(value = 5, message = "Rating must be at most 5.")
	private Integer rating;
	
	@Size(max = 200, message = "Report reason cannot exceed 200 characters.")
	private String feedback;
	
	@Size(max = 200, message = "Report reason cannot exceed 200 characters.")
	private String reportReason;
}
