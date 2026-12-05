package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");
        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Email is not valid.");
        }
        Student student = new Student(IdGenerator.getNextStudentId(),
                firstName.trim(), lastName.trim(), email.trim(), batch.trim());
        students.add(student);
        return student;
    }

    /** Overload: add a student without an email. */
    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");
        Student student = new Student(IdGenerator.getNextStudentId(),
                firstName.trim(), lastName.trim(), batch.trim());
        students.add(student);
        return student;
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student", id);
    }

    public void updateStudent(int id, String newBatch, String newEmail)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (newBatch != null && !newBatch.trim().isEmpty()) {
            student.setBatch(newBatch.trim());
        }
        if (newEmail != null && !newEmail.trim().isEmpty()) {
            if (!InputValidator.isValidEmail(newEmail)) {
                throw new InvalidInputException("Email is not valid.");
            }
            student.setEmail(newEmail.trim());
        }
    }

    /** Soft delete: marks the student inactive. */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        findStudentById(id).setActive(false);
    }

    /** Hard delete, kept for completeness. */
    public void removeStudent(int id) throws EntityNotFoundException {
        students.remove(findStudentById(id));
    }
}
