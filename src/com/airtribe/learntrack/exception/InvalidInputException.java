package com.airtribe.learntrack.exception;

/** Thrown when user input or a business rule is violated. */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
