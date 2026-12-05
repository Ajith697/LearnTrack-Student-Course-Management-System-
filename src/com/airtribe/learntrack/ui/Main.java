package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

/** Console UI: shows menus, reads input, delegates to services. */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = prompt("Choose an option: ");
            if (choice == null) {
                break; // end of input
            }
            try {
                switch (choice.trim()) {
                    case "1": studentMenu(); break;
                    case "2": courseMenu(); break;
                    case "3": enrollmentMenu(); break;
                    case "0": running = false; break;
                    default: System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMainMenu() {
        System.out.println("\n===== LearnTrack =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    private static String prompt(String message) {
        System.out.print(message);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private static int promptInt(String message) throws Exception {
        String input = prompt(message);
        if (input == null) {
            throw new Exception("No input available.");
        }
        return InputValidator.parseInt(input, "Value");
    }

    // ---------- Students ----------
    private static void studentMenu() {
        System.out.println("\n-- Students --");
        System.out.println("1. Add student\n2. View all students\n3. Search by ID\n4. Deactivate student\n0. Back");
        try {
            switch (prompt("Choose: ").trim()) {
                case "1": addStudent(); break;
                case "2": printAll(studentService.listStudents(), "No students found."); break;
                case "3": System.out.println(studentService.findStudentById(promptInt("Student ID: "))); break;
                case "4":
                    studentService.deactivateStudent(promptInt("Student ID: "));
                    System.out.println("Student deactivated.");
                    break;
                case "0": break;
                default: System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addStudent() throws Exception {
        String first = prompt("First name: ");
        String last = prompt("Last name: ");
        String email = prompt("Email (leave blank to skip): ");
        String batch = prompt("Batch: ");
        Student s = (email == null || email.trim().isEmpty())
                ? studentService.addStudent(first, last, batch)
                : studentService.addStudent(first, last, email, batch);
        System.out.println("Added: " + s);
    }

    // ---------- Courses ----------
    private static void courseMenu() {
        System.out.println("\n-- Courses --");
        System.out.println("1. Add course\n2. View all courses\n3. Activate course\n4. Deactivate course\n0. Back");
        try {
            switch (prompt("Choose: ").trim()) {
                case "1":
                    String name = prompt("Course name: ");
                    String desc = prompt("Description: ");
                    int weeks = promptInt("Duration (weeks): ");
                    System.out.println("Added: " + courseService.addCourse(name, desc, weeks));
                    break;
                case "2": printAll(courseService.listCourses(), "No courses found."); break;
                case "3":
                    courseService.setCourseActive(promptInt("Course ID: "), true);
                    System.out.println("Course activated.");
                    break;
                case "4":
                    courseService.setCourseActive(promptInt("Course ID: "), false);
                    System.out.println("Course deactivated.");
                    break;
                case "0": break;
                default: System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- Enrollments ----------
    private static void enrollmentMenu() {
        System.out.println("\n-- Enrollments --");
        System.out.println("1. Enroll student\n2. View enrollments for a student\n"
                + "3. Mark completed\n4. Mark cancelled\n0. Back");
        try {
            switch (prompt("Choose: ").trim()) {
                case "1":
                    int sid = promptInt("Student ID: ");
                    int cid = promptInt("Course ID: ");
                    System.out.println("Enrolled: " + enrollmentService.enrollStudent(sid, cid));
                    break;
                case "2":
                    ArrayList<Enrollment> list =
                            enrollmentService.listEnrollmentsForStudent(promptInt("Student ID: "));
                    printAll(list, "No enrollments for this student.");
                    break;
                case "3":
                    enrollmentService.updateStatus(promptInt("Enrollment ID: "), EnrollmentStatus.COMPLETED);
                    System.out.println("Marked completed.");
                    break;
                case "4":
                    enrollmentService.updateStatus(promptInt("Enrollment ID: "), EnrollmentStatus.CANCELLED);
                    System.out.println("Marked cancelled.");
                    break;
                case "0": break;
                default: System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static <T> void printAll(ArrayList<T> items, String emptyMessage) {
        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (T item : items) {
            System.out.println(item);
        }
    }
}
