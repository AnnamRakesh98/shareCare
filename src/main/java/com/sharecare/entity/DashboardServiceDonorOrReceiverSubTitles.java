package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "dashboard_service_donor_or_receiver_sub_title")
public class DashboardServiceDonorOrReceiverSubTitles {
    @Id
    @JsonSerialize(using = ObjectIdSerializer.class)
    private ObjectId objId;
    private String subtitle;
    private byte[] image;
    
    @Field(name = "donorOrReceiverId")
    private String donorOrReceiverId;  // Reference to the donor's ID
}
