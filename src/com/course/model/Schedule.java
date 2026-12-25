package com.course.model;

public class Schedule {
    private static final String[] DAY = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};

    private final int day;
    private final int startPeriod;
    private final int endPeriod;

    public Schedule(int day, int startPeriod, int endPeriod) {
        this.day = day;
        this.startPeriod = startPeriod;
        this.endPeriod = endPeriod;
    }

    //转换字符串
    public static Schedule parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("上课时间不能为空");
        }
        String trimmed = text.trim();
        int day = -1;
        for (int i = 0; i < DAY.length; i++) {
            if (trimmed.startsWith(DAY[i])) {
                day = i + 1;
                break;
            }
        }
        int startIndex = trimmed.indexOf('第');
        int dashIndex = trimmed.indexOf('-');
        int endIndex = trimmed.indexOf('节');
        if (day < 0 || startIndex < 0 || dashIndex < 0 || endIndex < 0) {
            throw new IllegalArgumentException("时间格式应为 周一第1-2节：" + text);
        }
        int start = Integer.parseInt(trimmed.substring(startIndex + 1, dashIndex).trim());
        int end = Integer.parseInt(trimmed.substring(dashIndex + 1, endIndex).trim());
        if (start < 1 || end > 8 || start > end) {
            throw new IllegalArgumentException("节次应在 1-8 之间：" + text);
        }
        return new Schedule(day, start, end);
    }


    //时间冲突
    public boolean conflictsWith(Schedule other) {
        if (this.day != other.day) {
            return false;
        }
        return this.startPeriod <= other.endPeriod && other.startPeriod <= this.endPeriod;
    }


    //get
    public int getDay() {
        return day;
    }

    public int getStartPeriod() {
        return startPeriod;
    }

    public int getEndPeriod() {
        return endPeriod;
    }

    public String getDayName() {
        return DAY[day - 1];
    }

    @Override
    public String toString() {
        return getDayName() + "第" + startPeriod + "-" + endPeriod + "节";
    }
}
