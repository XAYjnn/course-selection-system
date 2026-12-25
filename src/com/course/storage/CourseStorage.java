package com.course.storage;

import com.course.model.Course;
import com.course.model.Schedule;
import com.course.model.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CourseStorage {
    private static final String COURSE_FILE = "courses.txt";
    private static final String STUDENT_FILE = "students.txt";


    //读课文件
    public List<Course> loadCourses() throws IOException {
        File file = new File(COURSE_FILE);
        if (!file.exists()) {
            return presetCourses();
        }


        List<Course> courses = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                //拆分，
                String[] parts = line.split(",");
                if (parts.length < 6) {
                    throw new IOException("课程记录格式错误：" + line);
                }
                Course course = new Course(
                        parts[0].trim(),
                        parts[1].trim(),
                        Double.parseDouble(parts[2].trim()),
                        Schedule.parse(parts[3].trim()),
                        Integer.parseInt(parts[4].trim()),
                        Integer.parseInt(parts[5].trim()));
                courses.add(course);
            }
        } catch (NumberFormatException e) {
            throw new IOException("课程记录格式错误：" + e.getMessage());
        }
        if (courses.isEmpty()) {
            return presetCourses();
        }
        return courses;
    }


    //写课文件
    public void saveCourses(List<Course> courses) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(COURSE_FILE), StandardCharsets.UTF_8))) {
            for (Course course : courses) {
                writer.write(course.getId() + "," + course.getName() + ","
                        + course.getCredits() + "," + course.getSchedule() + ","
                        + course.getCapacity() + "," + course.getEnrolled());
                writer.newLine();
            }
        }
    }


//读学生
    public List<Student> loadStudents() throws IOException {
        File file = new File(STUDENT_FILE);
        if (!file.exists()) {
            return presetStudents();
        }


        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                Student student = new Student(parts[0].trim());
                for (int i = 1; i < parts.length; i++) {
                    if (!parts[i].trim().isEmpty()) {
                        student.addCourse(parts[i].trim().toUpperCase());
                    }
                }
                students.add(student);
            }
        }


        if (students.isEmpty()) {
            return presetStudents();
        }
        return students;
    }


    //写学生
    public void saveStudents(List<Student> students) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(STUDENT_FILE), StandardCharsets.UTF_8))) {
            for (Student student : students) {
                StringBuilder builder = new StringBuilder(student.getId());
                for (String courseId : student.getCourseIds()) {
                    builder.append(",").append(courseId);
                }
                writer.write(builder.toString());
                writer.newLine();
            }
        }
    }


    //预存课表
    public List<Course> presetCourses() {
        List<Course> list = new ArrayList<>();
        list.add(new Course("C001", "高等数学", 4.0, Schedule.parse("周一第1-2节"), 60, 0));
        list.add(new Course("C002", "线性代数", 3.0, Schedule.parse("周一第3-4节"), 60, 0));
        list.add(new Course("C003", "大学英语", 2.0, Schedule.parse("周一第5-6节"), 60, 0));
        list.add(new Course("C004", "Java程序设计", 4.0, Schedule.parse("周二第1-2节"), 60, 0));
        list.add(new Course("C005", "数据结构", 4.0, Schedule.parse("周二第3-4节"), 50, 0));
        list.add(new Course("C006", "离散数学", 3.0, Schedule.parse("周三第1-2节"), 50, 0));
        list.add(new Course("C007", "计算机网络", 3.0, Schedule.parse("周三第3-4节"), 50, 0));
        list.add(new Course("C008", "操作系统", 3.0, Schedule.parse("周四第1-2节"), 50, 0));
        list.add(new Course("C009", "数据库原理", 3.0, Schedule.parse("周四第3-4节"), 50, 0));
        list.add(new Course("C010", "概率论与数理统计", 3.5, Schedule.parse("周五第1-2节"), 60, 0));
        list.add(new Course("C011", "Web前端基础", 2.0, Schedule.parse("周一第7-8节"), 40, 0));
        list.add(new Course("C012", "Python编程", 2.5, Schedule.parse("周二第5-6节"), 40, 0));
        list.add(new Course("C013", "软件工程", 2.0, Schedule.parse("周三第5-6节"), 40, 0));
        list.add(new Course("C014", "编译原理", 3.0, Schedule.parse("周四第5-6节"), 40, 0));
        list.add(new Course("C015", "人工智能导论", 2.5, Schedule.parse("周五第3-4节"), 40, 0));
        list.add(new Course("C016", "计算机组成原理", 3.5, Schedule.parse("周二第7-8节"), 40, 0));
        list.add(new Course("C017", "移动应用开发", 2.0, Schedule.parse("周三第7-8节"), 30, 0));
        list.add(new Course("C018", "信息安全基础", 2.5, Schedule.parse("周四第7-8节"), 35, 0));
        list.add(new Course("C019", "算法设计与分析", 3.0, Schedule.parse("周五第5-6节"), 35, 0));
        list.add(new Course("C020", "创新创业实践", 1.0, Schedule.parse("周三第4-5节"), 30, 0));
        return list;
    }


    //预存学生
    public List<Student> presetStudents() {
        List<Student> list = new ArrayList<>();
        for (int i = 2024001; i <= 2024050; i++) {
            list.add(new Student(String.valueOf(i)));
        }
        return list;
    }
}
