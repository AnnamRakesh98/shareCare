package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "request_carousel")
public class RequestCarousel {
    @Id
    private ObjectId carouselId;
    private byte[] carouselPicture;
}
