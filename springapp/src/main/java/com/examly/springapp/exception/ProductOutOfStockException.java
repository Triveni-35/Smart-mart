package com.examly.springapp.exception;

public class ProductOutOfStockException  extends RuntimeException{
      public ProductOutOfStockException(String msg){
           super(msg);
      }
}
