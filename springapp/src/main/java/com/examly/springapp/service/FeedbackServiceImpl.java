package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.exception.FeedbackNotFoundException;
import com.examly.springapp.exception.UserNotFoundException;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.model.FeedbackDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.FeedbackRepo;
import com.examly.springapp.repository.UserRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepo feedbackRepo;
    private final  UserRepo userRepo;
    private final MapperService mapper;

    public FeedbackDTO createFeedback(FeedbackDTO feedback){
        Long userId=feedback.getUser().getUserId();
        User existingUser=userRepo.findById(userId).orElse(null);
        if(existingUser==null){
            log.error("User does not exist");
            throw new UserNotFoundException("User does not exist");
        }
        Feedback dbObj = mapper.feedbackDTOtoObj(feedback);
        dbObj.setUser(existingUser);
        feedbackRepo.save(dbObj);
        return mapper.feedbackObjtoDTO(dbObj);
    }
    public List<FeedbackDTO> getAllFeedback(){
        log.info("Fetched all feedbacks");
        List<Feedback> feedbacks = feedbackRepo.findAll();
        return feedbacks.stream().map(mapper::feedbackObjtoDTO).toList();
    }
    public FeedbackDTO deleteFeedback(Long feedbackId){
        Feedback deletedFeedback = feedbackRepo.findById(feedbackId).orElse(null);
          if(deletedFeedback==null){
            log.error("Feedback not found with ID :{}",feedbackId);
            throw new FeedbackNotFoundException("Feedback not found with ID "+feedbackId);
        }
        
        feedbackRepo.deleteById(feedbackId);
        log.info("Feedback with ID {} deleted",feedbackId);
        return mapper.feedbackObjtoDTO(deletedFeedback);
          
    }
    public List<FeedbackDTO> getFeedbackByUserId(Long userId){
        User user=userRepo.findById(userId).orElse(null);
        if(user==null){
            log.error("User with ID {} doesn't exist",userId);
            throw new UserNotFoundException("User with ID "+userId+" doesn't exist");
        }
        List<Feedback> feedbacks = feedbackRepo.findByUser_UserId(userId);
        if(feedbacks.isEmpty()){
            log.error("Feedback not found with User Id {}", userId);
            throw new FeedbackNotFoundException("Feedback not found with User Id" + userId);
        }
        return feedbacks.stream().map(mapper::feedbackObjtoDTO).toList();
    }
    public FeedbackDTO updateFeedback(Long feedbackId, FeedbackDTO feedback){
        Feedback existingFeedback = feedbackRepo.findById(feedbackId).orElse(null);
        if(existingFeedback==null){
            log.error("Feedback not found with ID {}", feedbackId);
            throw new FeedbackNotFoundException("Feedback not found with ID "+feedbackId);
        }
        Feedback dbObj = mapper.feedbackDTOtoObj(feedback);
        dbObj.setFeedbackId(feedbackId);
        dbObj.setUser(existingFeedback.getUser());
        feedbackRepo.save(dbObj);
        return mapper.feedbackObjtoDTO(dbObj);
    }
    @Override
    public FeedbackDTO getFeedbackById(Long feedbackId) {
        Feedback feedback = feedbackRepo.findById(feedbackId).orElse(null);
        if(feedback == null)
            throw new FeedbackNotFoundException("Feedback not found");
        return mapper.feedbackObjtoDTO(feedback);
    }
}
