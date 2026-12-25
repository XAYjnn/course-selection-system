package com.course;

import com.course.model.Course;
import com.course.model.Student;
import com.course.service.CourseService;
import com.course.storage.CourseStorage;
import com.course.util.InputUtil;
import com.course.view.ConsoleView;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputUtil input = new InputUtil(scanner);
        ConsoleView view = new ConsoleView();
        CourseStorage storage = new CourseStorage();

        List<Course> courses;
        List<Student> students;

        //读数据
        try {
            courses = storage.loadCourses();
            students = storage.loadStudents();
        } catch (IOException e) {
            view.line("读取数据文件失败：" + e.getMessage());
            view.line("使用初始课程和学生数据");
            courses = storage.presetCourses();
            students = storage.presetStudents();
        }



        CourseService service = new CourseService(courses, students);
        view.line("==== 学生选课系统 ====");


        //登录
        boolean running = true;
        while (running) {
            String studentId = input.readLineOrEmpty("请输入学号（直接回车退出）：");
            if (studentId.isEmpty()) {
                break;
            }

            //学号
            Student student = service.login(studentId);
            if (student == null) {
                view.line("学号不存在，请重新输入");
                continue;
            }
            view.line("欢迎，" + student.getId());


            //菜单
            boolean loggedIn = true;
            while (loggedIn) {
                view.line("1. 浏览课程  2. 选课  3. 退课  4. 个人课表  5. 退出登录");
                int choice = input.readInt("请选择：", 1, 5);
                switch (choice) {
                    case 1:
                        view.showCourses(service.getCoursesSorted());
                        break;
                    case 2: {
                        String courseId = input.readLine("请输入课程编号：");
                        view.line(service.enroll(student, courseId));
                        break;
                    }
                    case 3: {
                        String courseId = input.readLine("请输入课程编号：");
                        view.line(service.drop(student, courseId));
                        break;
                    }
                    case 4:
                        view.showTimetable(service.getTimetable(student));
                        break;
                    case 5:
                        loggedIn = false;
                        break;
                    default:
                        break;
                }
            }
        }

        try {
            storage.saveCourses(courses);
            storage.saveStudents(students);
            view.line("数据已保存，程序退出");
        } catch (IOException e) {
            view.line("保存数据失败：" + e.getMessage());
        }
    }
}
