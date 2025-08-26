package com.examly.springapp.exception;

public class NotAuthorizedException extends RuntimeException{
    
    public NotAuthorizedException(String message){
        super(message);
    }
}
