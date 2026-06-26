package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the LearnTrack console application.
 * Displays menus and delegates all logic to service classes.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   Welcome to LearnTrack v1.0               ");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1:
                    handleStudentMenu();
                    break;
                case 2:
                    handleCourseMenu();
                    break;
                case 3:
                    handleEnrollmentMenu();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("[!] Invalid option. Please try again.\n");
            }
        }
        scanner.close();
    }

    // ─── Main Menu ─────────────────────────────────────────────────────────────

    private static void printMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.println("=====================");
    }

    // ─── Student Menu ──────────────────────────────────────────────────────────

    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Reactivate Student");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudentById(); break;
                case 4: updateStudent(); break;
                case 5: deactivateStudent(); break;
                case 6: reactivateStudent(); break;
                case 0: back = true; break;
                default: System.out.println("[!] Invalid option.");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n-- Add Student --");
        String firstName = readString("First Name: ");
        String lastName  = readString("Last Name: ");
        String batch     = readString("Batch (e.g. Batch-3): ");
        System.out.print("Email (press Enter to skip): ");
        String email = scanner.nextLine().trim();

        try {
            Student student;
            if (email.isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("[OK] Student added: " + student);
        } catch (InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.listAllStudents();
        if (students.isEmpty()) {
            System.out.println("[i] No students found.");
            return;
        }
        System.out.println("\n-- All Students --");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudentById() {
        int id = readInt("Enter Student ID: ");
        try {
            Student student = studentService.findStudentById(id);
            System.out.println("[OK] Found: " + student);
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        try {
            studentService.findStudentById(id); // verify exists first
            String firstName = readString("New First Name: ");
            String lastName  = readString("New Last Name: ");
            System.out.print("New Email (press Enter to skip): ");
            String email = scanner.nextLine().trim();
            String batch = readString("New Batch: ");
            studentService.updateStudent(id, firstName, lastName, email.isEmpty() ? null : email, batch);
            System.out.println("[OK] Student updated successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        int id = readInt("Enter Student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            System.out.println("[OK] Student deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void reactivateStudent() {
        int id = readInt("Enter Student ID to reactivate: ");
        try {
            studentService.reactivateStudent(id);
            System.out.println("[OK] Student reactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    // ─── Course Menu ───────────────────────────────────────────────────────────

    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addCourse(); break;
                case 2: viewAllCourses(); break;
                case 3: activateCourse(); break;
                case 4: deactivateCourse(); break;
                case 0: back = true; break;
                default: System.out.println("[!] Invalid option.");
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n-- Add Course --");
        String name        = readString("Course Name: ");
        String description = readString("Description: ");
        int duration       = readInt("Duration (weeks): ");
        try {
            Course course = courseService.addCourse(name, description, duration);
            System.out.println("[OK] Course added: " + course);
        } catch (InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.listAllCourses();
        if (courses.isEmpty()) {
            System.out.println("[i] No courses found.");
            return;
        }
        System.out.println("\n-- All Courses --");
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private static void activateCourse() {
        int id = readInt("Enter Course ID to activate: ");
        try {
            courseService.activateCourse(id);
            System.out.println("[OK] Course activated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        int id = readInt("Enter Course ID to deactivate: ");
        try {
            courseService.deactivateCourse(id);
            System.out.println("[OK] Course deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    // ─── Enrollment Menu ───────────────────────────────────────────────────────

    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments for Student");
            System.out.println("3. View All Enrollments");
            System.out.println("4. Mark Enrollment as Completed");
            System.out.println("5. Cancel Enrollment");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: enrollStudent(); break;
                case 2: viewEnrollmentsForStudent(); break;
                case 3: viewAllEnrollments(); break;
                case 4: markEnrollmentCompleted(); break;
                case 5: cancelEnrollment(); break;
                case 0: back = true; break;
                default: System.out.println("[!] Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        int studentId = readInt("Enter Student ID: ");
        int courseId  = readInt("Enter Course ID: ");
        try {
            studentService.findStudentById(studentId);
            courseService.findCourseById(courseId);
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("[OK] Enrollment created: " + enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Enter Student ID: ");
        try {
            studentService.findStudentById(studentId);
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("[i] No enrollments found for student " + studentId);
            } else {
                for (Enrollment e : enrollments) {
                    System.out.println(e);
                }
            }
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.listAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("[i] No enrollments found.");
            return;
        }
        System.out.println("\n-- All Enrollments --");
        for (Enrollment e : enrollments) {
            System.out.println(e);
        }
    }

    private static void markEnrollmentCompleted() {
        int id = readInt("Enter Enrollment ID to mark as completed: ");
        try {
            enrollmentService.markCompleted(id);
            System.out.println("[OK] Enrollment marked as COMPLETED.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        int id = readInt("Enter Enrollment ID to cancel: ");
        try {
            enrollmentService.cancelEnrollment(id);
            System.out.println("[OK] Enrollment CANCELLED.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    // ─── Input Helpers ─────────────────────────────────────────────────────────

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }
}
