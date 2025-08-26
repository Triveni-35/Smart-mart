package com.examly.springapp.service;
import java.util.List;
import com.examly.springapp.model.FeedbackDTO;

public interface FeedbackService {
    
    FeedbackDTO createFeedback(FeedbackDTO feedback);
    FeedbackDTO getFeedbackById(Long feedbackId);
    List<FeedbackDTO> getAllFeedback();
    FeedbackDTO deleteFeedback(Long feedbackId);
    List<FeedbackDTO> getFeedbackByUserId(Long userId);
}