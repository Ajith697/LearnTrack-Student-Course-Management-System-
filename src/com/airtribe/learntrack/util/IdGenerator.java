package com.airtribe.learntrack.util;

/** Static counters that hand out unique IDs. */
public class IdGenerator {
    private static int studentIdCounter = 0;
    private static int trainerIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    private IdGenerator() { }

    public static int getNextStudentId() { return ++studentIdCounter; }
    public static int getNextTrainerId() { return ++trainerIdCounter; }
    public static int getNextCourseId() { return ++courseIdCounter; }
    public static int getNextEnrollmentId() { return ++enrollmentIdCounter; }
}
