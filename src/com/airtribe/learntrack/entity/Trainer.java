package com.airtribe.learntrack.entity;

/**
 * Represents a trainer in the system.
 * Extends Person to demonstrate inheritance alongside Student.
 * Not used heavily in the menu, but shows the same Person hierarchy.
 */
public class Trainer extends Person {

    private String expertise;

    public Trainer() {
        super();
    }

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
    }

    // Overrides to show trainer-specific display name
    @Override
    public String getDisplayName() {
        return firstName + " " + lastName + " (Trainer - " + expertise + ")";
    }

    public String getExpertise() { return expertise; }
    public void setExpertise(String expertise) { this.expertise = expertise; }

    @Override
    public String toString() {
        return String.format("Trainer{id=%d, name='%s', email='%s', expertise='%s'}",
                id, getDisplayName(), email, expertise);
    }
}
