package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(String name, String description, int durationInWeeks)
            throws InvalidInputException {
        InputValidator.requireNonBlank(name, "Course name");
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be greater than 0.");
        }
        Course course = new Course(IdGenerator.getNextCourseId(), name.trim(),
                description == null ? "" : description.trim(), durationInWeeks);
        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    public void setCourseActive(int id, boolean active) throws EntityNotFoundException {
        findCourseById(id).setActive(active);
    }
}
