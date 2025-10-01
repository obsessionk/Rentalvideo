package com.crio.RentVideo.exception;

public class MaxRentalLimitException extends RuntimeException {
    public MaxRentalLimitException(String message) {
        super(message);
    }
}
