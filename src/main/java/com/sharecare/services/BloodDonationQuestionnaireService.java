package com.sharecare.services;

import org.bson.types.ObjectId;

import com.sharecare.dto.BloodDonationQuestionnaireDTO;
import com.sharecare.dto.ResponseDTOforAll;

public interface BloodDonationQuestionnaireService {

    ResponseDTOforAll saveQuestionnaire(BloodDonationQuestionnaireDTO questionnaire);

    ResponseDTOforAll getAllQuestionnaires();
    ResponseDTOforAll getQuestionnaireById(int id);

    ResponseDTOforAll updateQuestionnaire(int id, BloodDonationQuestionnaireDTO dto);

    ResponseDTOforAll deleteQuestionnaire(int id);

//    ResponseDTOforAll getQuestionnaireById(ObjectId id);
//
//    ResponseDTOforAll updateQuestionnaire(ObjectId id, BloodDonationQuestionnaireDTO dto);
//
//    ResponseDTOforAll deleteQuestionnaire(ObjectId id);
}
