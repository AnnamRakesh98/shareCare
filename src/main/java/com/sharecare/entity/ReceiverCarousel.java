package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

@Data
@Document(collection = "receiver_carousel")
public class ReceiverCarousel {
    
    @Id
    private ObjectId carouselId;
    private byte[] carouselPicture;
}
