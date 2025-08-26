package com.examly.springapp.exception;

public class DuplicateProductNameException extends RuntimeException{
    
    public DuplicateProductNameException(String message){
        super(message);
    }
}
