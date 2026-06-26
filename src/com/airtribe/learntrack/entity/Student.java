package com.airtribe.learntrack.entity;

/**
 * Represents a student in the LearnTrack system.
 * Extends Person and adds batch and active status.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    // Default constructor
    public Student() {
        super();
        this.active = true;
    }

    // Constructor overload 1: without email
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    // Constructor overload 2: with email (full parameterized)
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    // Overrides Person's getDisplayName to include batch info
    @Override
    public String getDisplayName() {
        return firstName + " " + lastName + " [Batch: " + batch + "]";
    }

    // Getters and Setters
    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', email='%s', batch='%s', active=%b}",
                id, getDisplayName(), email != null ? email : "N/A", batch, active);
    }
}
