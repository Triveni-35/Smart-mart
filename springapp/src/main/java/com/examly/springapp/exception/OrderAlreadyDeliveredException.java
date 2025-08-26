package com.examly.springapp.exception;

public class OrderAlreadyDeliveredException extends RuntimeException {
    public OrderAlreadyDeliveredException(String msg){
        super(msg);
    }
}
