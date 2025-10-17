package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

@Data
@Document(collection = "donor_carousel")
public class DonorCarousel {
    
    @Id
    private ObjectId carouselId;
    private byte[] carouselPicture;
}
