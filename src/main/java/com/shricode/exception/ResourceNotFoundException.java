package com.shricode.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String ex){
        super(ex);
    }
}
