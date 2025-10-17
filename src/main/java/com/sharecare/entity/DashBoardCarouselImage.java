package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.*;

@Data
@Document(collection = "dashboard_carousel_images") // Suitable document name
public class DashBoardCarouselImage {

	@Id
	private ObjectId carouselId;

	private byte[] carouselPicture; // Single image as a byte array
//	private String carouselPictureName; // Single image name
//	private String carouselPictureType; // Single image type
}