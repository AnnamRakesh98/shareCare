
package com.sharecare.entity;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "bloodDonation_questionnaire")
public class BloodDonationQuestionnaire {
    @Id
    private int id;  // Ensures uniqueness
    private String question;
    private List<String> options;
}

