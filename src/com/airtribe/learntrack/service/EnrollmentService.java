package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Enrollment.Status;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles all business logic related to Enrollments.
 */
public class EnrollmentService {

    private final ArrayList<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enrolls a student in a course.
     * Both IDs must belong to existing entities — caller is responsible for validating.
     */
    public Enrollment enrollStudent(int studentId, int courseId) throws InvalidInputException {
        // Prevent duplicate active enrollment
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId
                    && e.getCourseId() == courseId
                    && e.getStatus() == Status.ACTIVE) {
                throw new InvalidInputException(
                        "Student " + studentId + " is already actively enrolled in course " + courseId + ".");
            }
        }
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollments.add(enrollment);
        return enrollment;
    }

    /**
     * Returns all enrollments for a given student.
     */
    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) result.add(e);
        }
        return result;
    }

    /**
     * Returns all enrollments.
     */
    public List<Enrollment> listAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    /**
     * Finds an enrollment by its ID.
     */
    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) return e;
        }
        throw new EntityNotFoundException("Enrollment", id);
    }

    /**
     * Marks an enrollment as COMPLETED.
     */
    public void markCompleted(int enrollmentId) throws EntityNotFoundException {
        findEnrollmentById(enrollmentId).setStatus(Status.COMPLETED);
    }

    /**
     * Marks an enrollment as CANCELLED.
     */
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        findEnrollmentById(enrollmentId).setStatus(Status.CANCELLED);
    }
}
