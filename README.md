# LearnTrack

LearnTrack is a Student Course Management System designed to manage students and courses efficiently. A console-based **Student & Course Management System** in Core Java. Admins can manage students, courses and enrollments. All data is held in memory using `ArrayList`s.

## Features
- **Students:** add, view all, search by ID, deactivate (soft delete)
- **Courses:** add, view all, activate/deactivate
- **Enrollments:** enroll a student, view a student's enrollments, mark completed/cancelled
- Invalid input (bad menu option, non-numeric ID, unknown IDs) shows a clean message instead of crashing.

## Project Structure
```
src/com/airtribe/learntrack/
  entity/     Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
  service/    StudentService, CourseService, EnrollmentService
  ui/         Main (menu-driven console)
  exception/  EntityNotFoundException, InvalidInputException
  util/       IdGenerator, InputValidator
docs/         Setup_Instructions.md, JVM_Basics.md, Design_Notes.md
```

## How to Compile and Run
Requires JDK 11+ (built with JDK 25).
```bash
cd LearnTrack
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out com.airtribe.learntrack.ui.Main
```

## Class Diagram
```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getFullName() String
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
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
    class StudentService {
        +addStudent() Student
        +listStudents() ArrayList
        +findStudentById(int) Student
        +updateStudent(int, String, String)
        +deactivateStudent(int)
        +removeStudent(int)
    }
    class CourseService {
        +addCourse() Course
        +listCourses() ArrayList
        +findCourseById(int) Course
        +setCourseActive(int, boolean)
    }
    class EnrollmentService {
        +enrollStudent(int, int) Enrollment
        +listEnrollmentsForStudent(int) ArrayList
        +updateStatus(int, EnrollmentStatus)
    }
    class IdGenerator {
        <<utility>>
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class InputValidator {
        <<utility>>
    }
    class Main
    class EntityNotFoundException
    class InvalidInputException

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator
    StudentService ..> EntityNotFoundException
    EnrollmentService ..> InvalidInputException
```

## Documentation
- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)
