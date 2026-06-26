# LearnTrack — Student & Course Management System

A console-based Student & Course Management System built in **Core Java**, covering OOP fundamentals, collections, exception handling, and clean code principles.

---

## Project Structure

```
learntrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/         # Student, Course, Enrollment, Person, Trainer
│       ├── service/        # StudentService, CourseService, EnrollmentService
│       ├── ui/             # Main.java (console menu)
│       ├── exception/      # EntityNotFoundException, InvalidInputException
│       └── util/           # IdGenerator, InputValidator
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

---

## How to Compile

```bash
find src -name "*.java" | xargs javac -d out
```

## How to Run

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

---

## Features

**Student Management**
- Add student (with or without email — constructor overloading)
- View all students
- Search by ID
- Update student details
- Deactivate / Reactivate (soft delete)

**Course Management**
- Add course
- View all courses
- Activate / Deactivate a course

**Enrollment Management**
- Enroll a student in a course (duplicate-active check included)
- View enrollments for a specific student
- View all enrollments
- Mark as COMPLETED or CANCELLED

---

## Class Diagram

```mermaid
classDiagram

    class Person {
        #int id
        #String firstName
        #String lastName
        #String email
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }

    class Trainer {
        -String expertise
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -Status status
        <<enum>> Status
    }

    class StudentService {
        -ArrayList~Student~ students
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findStudentById(int) Student
        +listAllStudents() List
        +deactivateStudent(int)
        +reactivateStudent(int)
        +updateStudent(...)
    }

    class CourseService {
        -ArrayList~Course~ courses
        +addCourse(name, desc, weeks) Course
        +findCourseById(int) Course
        +listAllCourses() List
        +activateCourse(int)
        +deactivateCourse(int)
    }

    class EnrollmentService {
        -ArrayList~Enrollment~ enrollments
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsForStudent(int) List
        +markCompleted(int)
        +cancelEnrollment(int)
    }

    class IdGenerator {
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        +static getNextStudentId() int
        +static getNextCourseId() int
        +static getNextEnrollmentId() int
    }

    class EntityNotFoundException {
    }

    class InvalidInputException {
    }

    Person <|-- Student : extends
    Person <|-- Trainer : extends

    StudentService --> Student : manages
    CourseService --> Course : manages
    EnrollmentService --> Enrollment : manages

    StudentService ..> IdGenerator : uses
    CourseService ..> IdGenerator : uses
    EnrollmentService ..> IdGenerator : uses

    StudentService ..> EntityNotFoundException : throws
    CourseService ..> EntityNotFoundException : throws
    EnrollmentService ..> EntityNotFoundException : throws
    StudentService ..> InvalidInputException : throws

    Exception <|-- EntityNotFoundException : extends
    Exception <|-- InvalidInputException : extends
```

---

## OOP Concepts Demonstrated

| Concept | Where |
|---|---|
| Encapsulation | All entity classes use `private` fields + getters/setters |
| Inheritance | `Student` and `Trainer` extend `Person` |
| Polymorphism | `getDisplayName()` overridden in `Student` and `Trainer` |
| Constructor overloading | `Student` has two constructors (with/without email) |
| Static members | `IdGenerator` counters and methods |
| Custom exceptions | `EntityNotFoundException`, `InvalidInputException` |
| Collections | `ArrayList<Student>`, `ArrayList<Course>`, `ArrayList<Enrollment>` |
| Enums | `Enrollment.Status` (ACTIVE, COMPLETED, CANCELLED) |

---

## Docs

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)
