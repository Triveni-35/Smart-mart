package com.examly.springapp.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackDTO {
    
    private Long feedbackId;
    private UserDTO user;
    @NotBlank(message = "Message should not be blank")
    private String message;
    @Min(value = 1,message = "Rating can not be less than 1")
	@Max(value = 5,message = "Rating must be between 1 and 5")
    private Integer rating;
}
