package com.examly.springapp.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.examly.springapp.pojo.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> methodArgumentNotValidException(MethodArgumentNotValidException methodArgumentNotValidException){
        Map<String, String> errors = new HashMap<>();
        methodArgumentNotValidException.getBindingResult()
                    .getAllErrors().stream()
                    .forEach(error -> errors.put(((FieldError) error).getField(), error.getDefaultMessage()));
        ErrorResponse response=new ErrorResponse(errors.toString());
        return ResponseEntity.status(400).body(response);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse> userNotFoundException(UserNotFoundException userNotFoundException){
        return ResponseEntity.status(409).body(new ApiResponse(userNotFoundException.getMessage()));
    }
    @ExceptionHandler(AdminNotFoundException.class)
    public ResponseEntity<ApiResponse> adminNotFoundException(AdminNotFoundException adminNotFoundException){
        return ResponseEntity.status(409).body(new ApiResponse(adminNotFoundException.getMessage()));
    }
    @ExceptionHandler(PasswordMismatchException.class)
    public ResponseEntity<ApiResponse> passwordMismatchException(PasswordMismatchException passwordMismatchException){
        return ResponseEntity.status(409).body(new ApiResponse(passwordMismatchException.getMessage()));
    }
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiResponse> productNotFound(ProductNotFoundException productNotFound){
        return ResponseEntity.status(409).body(new ApiResponse(productNotFound.getMessage()));
    }
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ApiResponse> duplicateEmailException(DuplicateEmailException duplicateEmailException){
        return ResponseEntity.status(409).body(new ApiResponse(duplicateEmailException.getMessage()));
    }
    @ExceptionHandler(FeedbackNotFoundException.class)
    public ResponseEntity<ApiResponse> feedbackNotFoundException(FeedbackNotFoundException feedbackNotFoundException){
        return ResponseEntity.status(409).body(new ApiResponse(feedbackNotFoundException.getMessage()));
    }
    @ExceptionHandler(NotAuthorizedException.class)
    public ResponseEntity<ApiResponse> notAuthorizedException(NotAuthorizedException notAuthorizedException){
        return ResponseEntity.status(403).body(new ApiResponse(notAuthorizedException.getMessage()));
    }
    @ExceptionHandler(DuplicateProductNameException.class)
    public ResponseEntity<ApiResponse> duplicateProductNameException(DuplicateProductNameException duplicateProductNameException){
        return ResponseEntity.status(403).body(new ApiResponse(duplicateProductNameException.getMessage()));
    }
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ApiResponse> categoryNotFoundException(CategoryNotFoundException categoryNotFoundException){
        return ResponseEntity.status(403).body(new ApiResponse(categoryNotFoundException.getMessage()));
    }
    @ExceptionHandler(ProductOutOfStockException.class)
    public ResponseEntity<ApiResponse> productOutOfStock(ProductOutOfStockException productOutOfStock){
        return ResponseEntity.status(404).body(new ApiResponse(productOutOfStock.getMessage()));
    }
    @ExceptionHandler(UserNotAuthorizedException.class)
    public ResponseEntity<ApiResponse> userNotAuthorized(UserNotAuthorizedException userNotAuthorized){
        return ResponseEntity.status(403).body(new ApiResponse(userNotAuthorized.getMessage()));
    }
    @ExceptionHandler(OrderAlreadyDeliveredException.class)
    public ResponseEntity<ApiResponse> orderDelivered(OrderAlreadyDeliveredException orderDelivered){
        return ResponseEntity.status(400).body(new ApiResponse(orderDelivered.getMessage()));
    }
}
