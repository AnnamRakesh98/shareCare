package com.sharecare.services;

import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sharecare.dto.FeedbackReceiverDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.FeedbackReceiver;
import com.sharecare.repository.FeedbackReceiverRepository;

import jakarta.validation.Valid;

@Service
public class FeedbackReceiverServiceImpl implements FeedbackReceiverService {
	@Autowired
	private FeedbackReceiverRepository feedbackReceiverRepository;

	@Override
	public ResponseDTOforAll submtingRating(@Valid FeedbackReceiverDTO feedbackReceiverDTO) {

		try {
			if (feedbackReceiverDTO.getRating() == null) {
				throw new IllegalArgumentException("Invalid input: Provide only a rating between 1 and 5.");
			}
			
			ObjectId donorId = new ObjectId(feedbackReceiverDTO.getDonorId());
			ObjectId receiverId = new ObjectId(feedbackReceiverDTO.getReceiverId());
			FeedbackReceiver feedbackReceiver = new FeedbackReceiver();
			feedbackReceiver.setDonorId(donorId);
			feedbackReceiver.setReceiverId(receiverId);
			feedbackReceiver.setRating(feedbackReceiverDTO.getRating());
			feedbackReceiver.setFeedback(feedbackReceiverDTO.getFeedback());
			FeedbackReceiver savedRating = feedbackReceiverRepository.save(feedbackReceiver);
			return new ResponseDTOforAll(true, savedRating, "Rating submitted successfully.",
					HttpStatus.CREATED.value());
		} catch (Exception ex) {
			throw new RuntimeException("Error occuring while submiting rating" + ex.getMessage());
		}

	}

	@Override
	public ResponseDTOforAll submitReport(@Valid FeedbackReceiverDTO feedbackDTO) {
		try {
			if (feedbackDTO.getReportReason() == null ) {
				throw new IllegalArgumentException(
						"Invalid input: Provide only a valid report reason (max 200 characters).");
			}
			ObjectId donorId = new ObjectId(feedbackDTO.getDonorId());
			ObjectId receiverId = new ObjectId(feedbackDTO.getReceiverId());
			FeedbackReceiver feedback = new FeedbackReceiver();
			feedback.setDonorId(donorId);
			feedback.setReceiverId(receiverId);
			feedback.setReportReason(feedbackDTO.getReportReason());
			FeedbackReceiver savedReporting = feedbackReceiverRepository.save(feedback);
			return new ResponseDTOforAll(true, savedReporting, "Report submitted successfully.",
					HttpStatus.CREATED.value());
		} catch (Exception e) {
			throw new RuntimeException("Error occuring while submitting report: " + e.getMessage());
		}
	}

	@Override
	public Optional<FeedbackReceiver> getFeedbackForReceiver(ObjectId receiverId) {
		  try {
	            return feedbackReceiverRepository.findById(receiverId);
	        } catch (Exception e) {
	            throw new RuntimeException("Error while fetching feedback: " + e.getMessage());
	        }
		
	}

}
