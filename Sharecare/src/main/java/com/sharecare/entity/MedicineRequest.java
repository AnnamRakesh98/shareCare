package com.sharecare.entity;

import java.time.LocalDateTime;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.entity.enumclass.RequestStatus;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.Data;

@Data
@Document(collection = "medicinerequest")
public class MedicineRequest {
	
@JsonSerialize(using = ObjectIdSerializer.class)
  private  ObjectId id;

  private String medicineName;

  private String healthCondition;

  private String description;

  private RequestStatus status;
  @CreatedDate
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
  private LocalDateTime createdDate;
} 
