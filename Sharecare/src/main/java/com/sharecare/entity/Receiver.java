package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.sharecare.entity.enumclass.Gender;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "User")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Receiver {
	@Id
	private ObjectId objectId;
	private String fullName;
	private String mobileNumber;
	private String emailId;
	private boolean registrationCompleted;
	private int age;
	private Gender gender;
}
