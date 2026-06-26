package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles all business logic related to Courses.
 */
public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    /**
     * Adds a new course.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        InputValidator.requireNonBlank(courseName, "Course name");
        InputValidator.requirePositive(durationInWeeks, "Duration");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courses.add(course);
        return course;
    }

    /**
     * Returns all courses.
     */
    public List<Course> listAllCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Returns only active courses.
     */
    public List<Course> listActiveCourses() {
        List<Course> active = new ArrayList<>();
        for (Course c : courses) {
            if (c.isActive()) active.add(c);
        }
        return active;
    }

    /**
     * Finds a course by ID.
     */
    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) return c;
        }
        throw new EntityNotFoundException("Course", id);
    }

    /**
     * Activates a course.
     */
    public void activateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(true);
    }

    /**
     * Deactivates a course.
     */
    public void deactivateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(false);
    }
}
