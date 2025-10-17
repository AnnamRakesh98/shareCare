package com.sharecare.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sharecare.entity.BloodDonationQuestionnaire;

public interface BloodDonationQuestionnaireRepository extends MongoRepository<BloodDonationQuestionnaire, Integer> {
}
//public interface BloodDonationQuestionnaireRepository extends MongoRepository<BloodDonationQuestionnaire, ObjectId> {
//}
