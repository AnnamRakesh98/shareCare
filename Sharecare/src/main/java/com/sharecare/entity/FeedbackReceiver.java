package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "FeedbackReceiver")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackReceiver {
	@Id
	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId id;

	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId donorId;

	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId receiverId;

	
	private Integer rating;

	private String feedback;
	private String reportReason;
}
