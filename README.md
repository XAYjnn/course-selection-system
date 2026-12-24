# 学生选课系统

回声实验室 2026 年秋季 Java 方向招新最终考核项目，选题：项目二 学生选课系统。

## 功能

- 预置 20 门课程和 50 名学生，学号 2024001 到 2024050
- 学号登录，无效学号提示重输
- 浏览课程：按学分从高到低、相同学分按编号升序
- 选课：校验课程容量、是否重复选课、与已选课程时间冲突
- 退课：只能退本人已选课程
- 个人课表：按周一到周日分组显示
- 数据存盘：退出时写入 courses.txt 和 students.txt，重启后恢复

## 项目结构

```text
src/com/course/
├── Main.java                    程序入口，菜单循环
├── model/
│   ├── Schedule.java            上课时间，解析"周一第1-2节"，判断时间冲突
│   ├── Course.java              课程，编号、名称、学分、时间、容量、已选人数
│   └── Student.java             学生，学号和已选课程编号列表
├── service/
│   └── CourseService.java       选课、退课、排序、课表
├── storage/
│   └── CourseStorage.java       课程和学生的读写，预置数据
├── view/
│   └── ConsoleView.java         控制台输出
└── util/
    └── InputUtil.java           输入读取和校验
```

## 各层职责

model 只放数据，时间冲突判断放在 `Schedule.conflictsWith` 里。

service 只处理业务：选课时按顺序校验课程编号存在、有没有重复选、容量够不够、时间冲不冲突，全部通过才改数据。

storage 负责文件读写，文件不存在或损坏时退回预置数据，不影响程序启动。

view 只打印，util 只读输入。

## 编译运行

```bash
cd src
javac -encoding UTF-8 -d ../out com/course/*.java com/course/*/*.java
java -cp ../out com.course.Main
```

或者在 IDEA 里把 `src` 标记为源码根目录，运行 `Main`。

首次运行会在当前目录生成 `courses.txt` 和 `students.txt`。

## 数据格式

courses.txt 每行：`课程编号,名称,学分,上课时间,容量,已选人数`

students.txt 每行：`学号,课程编号1,课程编号2...`

## 注意

加载数据后会用学生选课记录重新统计每门课的已选人数，避免两个文件内容对不上。
