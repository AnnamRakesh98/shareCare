package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "media_carousel")
public class MediaCarousel {
    @Id
    private ObjectId carouselId;
    private String mediaUrlOrImage;  // Can store either Base64 image or video URL
}