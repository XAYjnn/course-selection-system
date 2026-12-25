package com.course.service;

import com.course.model.Course;
import com.course.model.Student;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private final List<Course> courses;
    private final List<Student> students;

    public CourseService(List<Course> courses, List<Student> students) {
        this.courses = courses;
        this.students = students;
        recount();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void recount() {
        for (Course course : courses) {
            course.setEnrolled(0);
        }
        for (Student student : students) {
            for (String courseId : student.getCourseIds()) {
                Course course = findCourse(courseId);
                if (course != null) {
                    course.addEnrolled();
                }
            }
        }
    }

    public Student login(String studentId) {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public Course findCourse(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId.trim().toUpperCase())) {
                return course;
            }
        }
        return null;
    }

    public List<Course> getCoursesSorted() {
        List<Course> result = new ArrayList<>(courses);
        result.sort((a, b) -> {
            int cmp = Double.compare(b.getCredits(), a.getCredits());
            if (cmp != 0) {
                return cmp;
            }
            return a.getId().compareTo(b.getId());
        });
        return result;
    }

    public String enroll(Student student, String courseId) {
        Course course = findCourse(courseId);
        if (course == null) {
            return "课程编号不存在";
        }
        if (student.hasCourse(course.getId())) {
            return "已经选过这门课";
        }
        if (course.isFull()) {
            return "该课程容量已满";
        }
        for (String id : student.getCourseIds()) {
            Course selected = findCourse(id);
            if (selected != null && selected.getSchedule().conflictsWith(course.getSchedule())) {
                return "与已选课程「" + selected.getName() + "」时间冲突";
            }
        }
        student.addCourse(course.getId());
        course.addEnrolled();
        return "选课成功：" + course.getName();
    }

    public String drop(Student student, String courseId) {
        Course course = findCourse(courseId);
        if (course == null) {
            return "课程编号不存在";
        }
        if (!student.removeCourse(course.getId())) {
            return "你没有选这门课";
        }
        course.removeEnrolled();
        return "退课成功：" + course.getName();
    }

    public List<Course> getTimetable(Student student) {
        List<Course> result = new ArrayList<>();
        for (String id : student.getCourseIds()) {
            Course course = findCourse(id);
            if (course != null) {
                result.add(course);
            }
        }
        result.sort((a, b) -> {
            int cmp = Integer.compare(a.getSchedule().getDay(), b.getSchedule().getDay());
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(a.getSchedule().getStartPeriod(), b.getSchedule().getStartPeriod());
        });
        return result;
    }
}
