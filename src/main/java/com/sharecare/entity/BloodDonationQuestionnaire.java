
package com.sharecare.entity;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "bloodDonation_questionnaire")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodDonationQuestionnaire {

//	@Id
//	@JsonSerialize(using = ObjectIdSerializer.class)
//	private ObjectId id;
	@Id
	private int id;

	private String question;

	private List<String> options;
}
