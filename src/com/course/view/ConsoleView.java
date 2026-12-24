package com.course.view;

import com.course.model.Course;

import java.util.List;

public class ConsoleView {

    public void line(String text) {
        System.out.println(text);
    }

    public void showCourses(List<Course> courses) {
        line(String.format("%-5s %-12s %-4s %-12s %s", "编号", "名称", "学分", "上课时间", "已选/容量"));
        for (Course course : courses) {
            line(course.toString());
        }
    }

    public void showTimetable(List<Course> timetable) {
        if (timetable.isEmpty()) {
            line("暂无选课记录");
            return;
        }
        String currentDay = "";
        for (Course course : timetable) {
            String day = course.getSchedule().getDayName();
            if (!day.equals(currentDay)) {
                currentDay = day;
                line(day + "：");
            }
            line("  " + course.getName() + "  " + course.getSchedule() + "  " + course.getCredits() + "学分");
        }
    }
}
