package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "donation_carousel")
public class DonationCarousel {
    @Id
    private ObjectId carouselId;  
    private byte[] carouselPicture;  
}
