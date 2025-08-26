package com.examly.springapp.exception;

public class AdminNotFoundException extends RuntimeException{
    
    public AdminNotFoundException(String message){
        super(message);
    }
}
