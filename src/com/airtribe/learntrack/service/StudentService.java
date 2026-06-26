package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles all business logic related to Students.
 */
public class StudentService {

    // In-memory store for students
    private final ArrayList<Student> students = new ArrayList<>();

    /**
     * Adds a new student (without email).
     */
    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        students.add(student);
        return student;
    }

    /**
     * Overloaded: adds a new student with email.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    /**
     * Returns all students (active and inactive).
     */
    public List<Student> listAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Returns only active students.
     */
    public List<Student> listActiveStudents() {
        List<Student> active = new ArrayList<>();
        for (Student s : students) {
            if (s.isActive()) active.add(s);
        }
        return active;
    }

    /**
     * Finds a student by ID.
     */
    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        throw new EntityNotFoundException("Student", id);
    }

    /**
     * Updates a student's details.
     */
    public void updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        if (batch != null && !batch.isBlank()) student.setBatch(batch);
    }

    /**
     * Deactivates a student (soft delete — does not remove from list).
     */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    /**
     * Reactivates a previously deactivated student.
     */
    public void reactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(true);
    }
}
