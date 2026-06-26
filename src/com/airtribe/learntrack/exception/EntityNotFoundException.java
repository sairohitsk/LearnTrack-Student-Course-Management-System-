package com.airtribe.learntrack.exception;

/**
 * Thrown when a Student, Course, or Enrollment is not found by ID.
 */
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(String entityType, int id) {
        super(entityType + " with ID " + id + " was not found.");
    }
}
