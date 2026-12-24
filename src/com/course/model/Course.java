package com.course.model;

public class Course {
    private final String id;
    private final String name;
    private final double credits;
    private final Schedule schedule;
    private final int capacity;
    private int enrolled;

    public Course(String id, String name, double credits, Schedule schedule, int capacity, int enrolled) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.schedule = schedule;
        this.capacity = capacity;
        this.enrolled = enrolled;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCredits() {
        return credits;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEnrolled() {
        return enrolled;
    }

    public boolean isFull() {
        return enrolled >= capacity;
    }

    public void setEnrolled(int enrolled) {
        this.enrolled = enrolled;
    }

    public void addEnrolled() {
        enrolled++;
    }

    public void removeEnrolled() {
        if (enrolled > 0) {
            enrolled--;
        }
    }

    @Override
    public String toString() {
        return String.format("%-5s %-12s %.1f  %-12s %2d/%2d",
                id, name, credits, schedule, enrolled, capacity);
    }
}