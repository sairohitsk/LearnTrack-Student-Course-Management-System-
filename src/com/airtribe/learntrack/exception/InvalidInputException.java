package com.airtribe.learntrack.exception;

/**
 * Thrown when user provides invalid or empty input.
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
