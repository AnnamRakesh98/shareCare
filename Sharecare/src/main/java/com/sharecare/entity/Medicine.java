package com.sharecare.entity;

import java.util.Date;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.entity.enumclass.Category;
import com.sharecare.entity.enumclass.DosageForm;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.Data;
@Data
@Document(collection = "Medicine")
public class Medicine {
	@Id
	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId id;

	private String medicineName;
	private Category category;
	private String manufacturerName;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date manufacturingDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date expiryDate;

	private DosageForm dosageForm;
	private String strength;
	private String description;

	@CreatedDate
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
	private Date createdAt;
}
