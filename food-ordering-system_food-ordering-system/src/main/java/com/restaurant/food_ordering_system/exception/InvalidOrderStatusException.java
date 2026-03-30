
package com.restaurant.food_ordering_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidOrderStatusException extends RuntimeException {

    private String currentStatus;
    private String attemptedTransition;

    public InvalidOrderStatusException(String currentStatus, 
                                       String attemptedTransition) {
        super(String.format(
            "Invalid status transition — cannot move from %s to %s",
            currentStatus, attemptedTransition));
        this.currentStatus = currentStatus;
        this.attemptedTransition = attemptedTransition;
    }

    //  Use this when cancellation is not allowed
    public InvalidOrderStatusException(String message) {
        super(message);
    }

    public String getCurrentStatus() { return currentStatus; }
    public String getAttemptedTransition() { return attemptedTransition; }
}