package com.sharecare.services;

import java.util.Optional;

import org.bson.types.ObjectId;

import com.sharecare.dto.FeedbackReceiverDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.FeedbackReceiver;

public interface FeedbackReceiverService {
ResponseDTOforAll submtingRating(FeedbackReceiverDTO feedbackReceiverDTO);
ResponseDTOforAll submitReport(FeedbackReceiverDTO feedbackDTO);
Optional<FeedbackReceiver> getFeedbackForReceiver(ObjectId receiverId);
}