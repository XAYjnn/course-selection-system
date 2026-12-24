package com.course.util;

import java.util.Scanner;

public class InputUtil {
    private final Scanner scanner;

    public InputUtil(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("输入不能为空，请重新输入");
        }
    }

    public String readLineOrEmpty(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("输入不能为空，请重新输入");
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("请输入 " + min + " 到 " + max + " 之间的整数");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("输入的不是整数，请重新输入");
            }
        }
    }
}
