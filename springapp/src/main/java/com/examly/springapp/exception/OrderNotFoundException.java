package com.examly.springapp.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String msg){
        super(msg);
    }
}
