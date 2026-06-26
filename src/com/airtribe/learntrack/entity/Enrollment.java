package com.airtribe.learntrack.entity;

import java.time.LocalDate;

/**
 * Represents a student's enrollment in a course.
 */
public class Enrollment {

    // Enum for enrollment status
    public enum Status {
        ACTIVE, COMPLETED, CANCELLED
    }

    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private Status status;

    // Default constructor
    public Enrollment() {
        this.enrollmentDate = LocalDate.now();
        this.status = Status.ACTIVE;
    }

    // Parameterized constructor
    public Enrollment(int id, int studentId, int courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now();
        this.status = Status.ACTIVE;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Enrollment{id=%d, studentId=%d, courseId=%d, date=%s, status=%s}",
                id, studentId, courseId, enrollmentDate, status);
    }
}
