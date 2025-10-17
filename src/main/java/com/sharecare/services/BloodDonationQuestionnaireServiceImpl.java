package com.sharecare.services;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodDonationQuestionnaireDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.BloodDonationQuestionnaire;
import com.sharecare.repository.BloodDonationQuestionnaireRepository;

@Service
public class BloodDonationQuestionnaireServiceImpl implements BloodDonationQuestionnaireService {

	@Autowired
	private BloodDonationQuestionnaireRepository repository;

	 @Autowired
	    private SequenceGeneratorService sequenceGenerator;
	// Save or Update a questionnaire
	public ResponseDTOforAll saveQuestionnaire(BloodDonationQuestionnaireDTO dto) {
		if ( dto.getQuestion() == null || dto.getOptions() == null) {
			return new ResponseDTOforAll(false, null, "please add questions ", HttpStatus.BAD_REQUEST.value());
		}
		try {
			BloodDonationQuestionnaire questionnaire = new BloodDonationQuestionnaire();
			questionnaire.setId(sequenceGenerator.generateSequence("bloodDonation_questionnaire"));		
			questionnaire.setQuestion(dto.getQuestion());
			questionnaire.setOptions(dto.getOptions());
			BloodDonationQuestionnaire savedQuations = repository.save(questionnaire);
			return new ResponseDTOforAll(true, savedQuations, "Questions added successfully ", HttpStatus.OK.value());
		} catch (Exception e) {
			ResponseDTOforAll response = new ResponseDTOforAll();
			response.setSuccess(false);
			response.setMessage("Error occuring while adding questions");
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			return response;
		}
	}

	// Retrieve all questionnaires
	public ResponseDTOforAll getAllQuestionnaires() {
		List<BloodDonationQuestionnaire> questionnaires = repository.findAll();
		return new ResponseDTOforAll(true, questionnaires, "All questionnaires retrieved successfully.",
				HttpStatus.OK.value());
	}

	// Retrieve a questionnaire by ID
//	public ResponseDTOforAll getQuestionnaireById(ObjectId id) {
		public ResponseDTOforAll getQuestionnaireById(int id) {
		Optional<BloodDonationQuestionnaire> questionnaire = repository.findById(id);
		if (questionnaire.isEmpty()) {
			ResponseDTOforAll response = new ResponseDTOforAll();
			response.setSuccess(false);
			response.setMessage("Questionnaire not found with this ID.");
			response.setStatus(HttpStatus.NOT_FOUND.value());
			return response;
		}
		return new ResponseDTOforAll(true, questionnaire.get(), "Questionnaire retrieved successfully.",
				HttpStatus.OK.value());
	}

//	public ResponseDTOforAll updateQuestionnaire(ObjectId id, BloodDonationQuestionnaireDTO dto) {
		public ResponseDTOforAll updateQuestionnaire(int id, BloodDonationQuestionnaireDTO dto) {
	    Optional<BloodDonationQuestionnaire> existingQuestion = repository.findById(id);
	    
	    if (existingQuestion.isEmpty()) {
	        return new ResponseDTOforAll(false, null, "Questionnaire not found with this ID.", HttpStatus.NOT_FOUND.value());
	    }

	    if (dto.getQuestion() == null || dto.getOptions() == null || dto.getOptions().isEmpty()) {
	        return new ResponseDTOforAll(false, null, "Invalid data provided.", HttpStatus.BAD_REQUEST.value());
	    }

	    BloodDonationQuestionnaire questionnaire = existingQuestion.get();
	    questionnaire.setQuestion(dto.getQuestion());
	    questionnaire.setOptions(dto.getOptions());

	    BloodDonationQuestionnaire updatedQuestionnaire = repository.save(questionnaire);
	    
	    if (updatedQuestionnaire == null) {
	        return new ResponseDTOforAll(false, null, "Failed to update questionnaire.", HttpStatus.INTERNAL_SERVER_ERROR.value());
	    }

	    return new ResponseDTOforAll(true, updatedQuestionnaire, "Questionnaire updated successfully.", HttpStatus.OK.value());
	}


	// Delete a questionnaire by ID
//	public ResponseDTOforAll deleteQuestionnaire(ObjectId id) {
		public ResponseDTOforAll deleteQuestionnaire(int id) {
		Optional<BloodDonationQuestionnaire> questionnaire = repository.findById(id);
		if (questionnaire.isEmpty()) {
			// throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Questionnaire not
			// found with this ID.");
			ResponseDTOforAll response = new ResponseDTOforAll();
			response.setSuccess(false);
			response.setMessage("Questionnaire not found with this ID.");
			response.setStatus(HttpStatus.NOT_FOUND.value());
			return response;
		}
		repository.deleteById(id);
		return new ResponseDTOforAll(true, null, "Questionnaire deleted successfully.", HttpStatus.OK.value());
	}

}
