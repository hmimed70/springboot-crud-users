package com.springhello.hi.exception;

public class DuplicateResourceException extends Throwable {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
