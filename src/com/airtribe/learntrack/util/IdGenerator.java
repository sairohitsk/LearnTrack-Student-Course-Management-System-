package com.airtribe.learntrack.util;

/**
 * Utility class providing auto-incrementing IDs for each entity type.
 * Uses static fields so counters are shared across all service instances.
 */
public class IdGenerator {

    // Static counters — one per entity type
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;
    private static int trainerIdCounter = 1;

    // Private constructor — this is a utility class, not meant to be instantiated
    private IdGenerator() {}

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }

    public static int getNextTrainerId() {
        return trainerIdCounter++;
    }
}
