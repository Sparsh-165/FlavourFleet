package com.example.restrauntproject.exception;

public class NoSuchRestaurantException extends RuntimeException {

    public NoSuchRestaurantException(String msg) {
        super(msg);
    }

    public class NoSuchRestaurantExistException extends RuntimeException {
        public NoSuchRestaurantExistException(String msg) {
            super(msg);
        }
    }
}
