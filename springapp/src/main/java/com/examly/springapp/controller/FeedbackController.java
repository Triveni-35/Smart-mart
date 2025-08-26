package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.FeedbackDTO;
import com.examly.springapp.service.FeedbackServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class FeedbackController {

    private final FeedbackServiceImpl feedbackServiceImpl;

    @PreAuthorize("hasAnyRole('USER')")
    @PostMapping("/feedback")
    public ResponseEntity<FeedbackDTO> createFeedback(@RequestBody @Valid FeedbackDTO feedback){
        log.info("Attempt to create feedback");
        feedback = feedbackServiceImpl.createFeedback(feedback);
        if(feedback!=null){
            log.info("Feedback created");
            return ResponseEntity.status(201).body(feedback);
        }
        return ResponseEntity.status(404).body(null);
    }
    
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/feedback")
    public ResponseEntity<List<FeedbackDTO>> getAllFeedback(){
        log.info("Attempt to fetch all feedbacks");
        List<FeedbackDTO> feedbacks = feedbackServiceImpl.getAllFeedback();
        if(feedbacks.isEmpty()){
            return ResponseEntity.status(404).body(null);
        }
        return ResponseEntity.status(200).body(feedbacks);
    }
    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/feedback/user/{userId}")
    public ResponseEntity<List<FeedbackDTO>> getFeedbacksByUserId(@PathVariable Long userId){
        log.info("Attempt to fetch all feedbacks of user with ID {}",userId);
        List<FeedbackDTO> feedbacks = feedbackServiceImpl.getFeedbackByUserId(userId);
        if(feedbacks.isEmpty()){
            return ResponseEntity.status(404).body(null);
        }
        else{
            log.info("Fetched all feedback with user Id {}",userId);
            return ResponseEntity.status(200).body(feedbacks);
        }
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @DeleteMapping("/feedback/{id}")
    public ResponseEntity<FeedbackDTO> deleteFeedback(@PathVariable Long id){
        log.info("Attempt to delete feedbacks with ID {}",id);
        FeedbackDTO feedback = feedbackServiceImpl.deleteFeedback(id);
        if(feedback==null){
            return ResponseEntity.status(404).body(null);
        }
        else{
            return ResponseEntity.status(200).body(feedback);
        }
    }
    
    @PreAuthorize("hasAnyRole('USER')")
    @PutMapping("/feedback/{id}")
    public ResponseEntity<FeedbackDTO> updateFeedback(@PathVariable Long id, @Valid @RequestBody FeedbackDTO feedback){
        log.info("Attempt to update feedbacks with ID {}",id);
        FeedbackDTO updatedFeedback=feedbackServiceImpl.updateFeedback(id, feedback);
        if(updatedFeedback==null){
            return ResponseEntity.status(404).body(null);
        }
        else{
            return ResponseEntity.status(200).body(updatedFeedback);
        }
    }
    

}
