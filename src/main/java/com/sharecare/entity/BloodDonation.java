package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "BloodDonation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloodDonation {
    @Id
    @JsonSerialize(using = ObjectIdSerializer.class)
    private ObjectId id;

    private String donorName;
    private long mobileNumber;
    private String bloodGroup;
    private Integer age;
    private String gender;
    private Double weight;
    private String address;
    private Double latitude;
    private Double longitude;
    private String tattoo;
    private String hivStatus;
    private String donorStatus;
    private String lastDonationDate;
    private Boolean consentGiven;
}