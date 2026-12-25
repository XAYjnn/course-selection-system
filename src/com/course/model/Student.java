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


    //查
    public boolean hasCourse(String courseId) {
        for (String id : courseIds) {
            if (id.equals(courseId)) {
                return true;
            }
        }
        return false;
    }


    //选课
    public void addCourse(String courseId) {
        if (!hasCourse(courseId)) {
            courseIds.add(courseId);
        }
    }


//退课
    public boolean removeCourse(String courseId) {
        for (int i = 0; i < courseIds.size(); i++) {
            if (courseIds.get(i).equals(courseId)) {
                courseIds.remove(i);
                return true;
            }
        }
        return false;
    }
}