package com.sharecare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.BloodDonationQuestionnaireDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.services.BloodDonationQuestionnaireService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/blood-donation-questionnaires")
public class BloodDonationQuestionnaireController {

    @Autowired
    private BloodDonationQuestionnaireService service;

    // Create or Update a questionnaire
    @PostMapping("/add-quations")
    public ResponseEntity<ResponseDTOforAll> createQuestionnaire(@Valid @RequestBody BloodDonationQuestionnaireDTO dto) {
    	ResponseDTOforAll response	= service.saveQuestionnaire(dto);
    	return ResponseEntity.status(response.getStatus()).body(response);
    }

    // Retrieve all questionnaires
    @GetMapping(("/get-all-quations"))
    public ResponseEntity<ResponseDTOforAll> getAllQuestionnaires() {
    	ResponseDTOforAll response = service.getAllQuestionnaires();
    	return ResponseEntity.status(response.getStatus()).body(response);
    }

    // Retrieve a questionnaire by ID
    @GetMapping("/get-quation-by-id/{id}")
//    public ResponseEntity<ResponseDTOforAll> getQuestionnaireById(@PathVariable String id) {
//    	ResponseDTOforAll response = service.getQuestionnaireById(new ObjectId(id));
    	public ResponseEntity<ResponseDTOforAll> getQuestionnaireById(@PathVariable int id) {
    		ResponseDTOforAll response = service.getQuestionnaireById(id);
    	return ResponseEntity.status(response.getStatus()).body(response);  
    	}
//     update quations 
    @PutMapping("/update-quation-by-id/{id}")
    public ResponseEntity<ResponseDTOforAll> updations(@PathVariable int id,@RequestBody BloodDonationQuestionnaireDTO dto){
    	ResponseDTOforAll response = service.updateQuestionnaire(id, dto);
//    	public ResponseEntity<ResponseDTOforAll> updations(@PathVariable String id,@RequestBody BloodDonationQuestionnaireDTO dto){
//    		ResponseDTOforAll response = service.updateQuestionnaire(new ObjectId(id), dto);
    	return ResponseEntity.status(response.getStatus()).body(response);
    }

    // Delete a questionnaire by ID
    @DeleteMapping("/Delete-quation-by-id/{id}")
    public ResponseEntity<ResponseDTOforAll> deleteQuestionnaire(@PathVariable int id) {
    	ResponseDTOforAll response =  service.deleteQuestionnaire(id);
//    	public ResponseEntity<ResponseDTOforAll> deleteQuestionnaire(@PathVariable String id) {
//    		ResponseDTOforAll response =  service.deleteQuestionnaire(new ObjectId(id));
    	return ResponseEntity.status(response.getStatus()).body(response);
    }
  

}
