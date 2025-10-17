package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.RECEIVER_FEEDBACK;
import static com.sharecare.utils.ShareCareUtils.RECEIVER_FEEDBACK_RATING;
import static com.sharecare.utils.ShareCareUtils.RECEIVER_FEEDBACK_REPORT;
import static com.sharecare.utils.ShareCareUtils.GET_RECEIVER_FEEDBACK;

import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.FeedbackReceiverDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.FeedbackReceiver;
import com.sharecare.services.FeedbackReceiverService;

@RestController
@RequestMapping(value=RECEIVER_FEEDBACK)
public class FeedbackReceiverController {
	@Autowired
	FeedbackReceiverService feedbackReceiverService;
	
	@PostMapping(value =RECEIVER_FEEDBACK_RATING)
	public ResponseEntity<ResponseDTOforAll> submitingRating(FeedbackReceiverDTO feedbackReceiverDTO){
		ResponseDTOforAll response=feedbackReceiverService.submtingRating(feedbackReceiverDTO);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
	@PostMapping(value = RECEIVER_FEEDBACK_REPORT)
	public ResponseEntity<ResponseDTOforAll> submitingReport(FeedbackReceiverDTO feedbackReceiverDTO){
		ResponseDTOforAll response=feedbackReceiverService.submitReport(feedbackReceiverDTO);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
	 @GetMapping(value=GET_RECEIVER_FEEDBACK)
	    public ResponseEntity<Optional<FeedbackReceiver>> getFeedbackForReceiver(@PathVariable String receiverId) {
		 ObjectId id=new ObjectId(receiverId);
	        try {
	            Optional<FeedbackReceiver> feedback = feedbackReceiverService.getFeedbackForReceiver(id);
	            return ResponseEntity.ok(feedback);
	        } catch (RuntimeException e) {
	            return ResponseEntity.badRequest().body(Optional.empty());
	        }
	    }
}
