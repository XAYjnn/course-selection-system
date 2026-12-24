package com.course.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String id;
    private final List<String> courseIds = new ArrayList<>();

    public Student(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<String> getCourseIds() {
        return courseIds;
    }

    public boolean hasCourse(String courseId) {
        for (String id : courseIds) {
            if (id.equalsIgnoreCase(courseId)) {
                return true;
            }
        }
        return false;
    }

    public void addCourse(String courseId) {
        if (!hasCourse(courseId)) {
            courseIds.add(courseId);
        }
    }

    public boolean removeCourse(String courseId) {
        for (int i = 0; i < courseIds.size(); i++) {
            if (courseIds.get(i).equalsIgnoreCase(courseId)) {
                courseIds.remove(i);
                return true;
            }
        }
        return false;
    }
}