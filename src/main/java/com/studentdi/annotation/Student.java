package com.studentdi.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("101")
    private int studentId;

    @Value("Alice Johnson")
    private String name;

    private String course;
    private int year;

    // Constructor Injection using @Autowired + @Value
    @Autowired
    public Student(
            @Value("101") int studentId,
            @Value("Alice Johnson") String name,
            @Value("Computer Science") String course,
            @Value("3") int year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Setter Injection - course overridden via setter
    @Value("Data Science")          // overrides constructor value via setter injection
    public void setCourse(String course) {
        this.course = course;
    }

    // Setter Injection - year overridden via setter
    @Value("2")
    public void setYear(int year) {
        this.year = year;
    }

    public int getStudentId()  { return studentId; }
    public String getName()    { return name;      }
    public String getCourse()  { return course;    }
    public int getYear()       { return year;      }

    @Override
    public String toString() {
        return "Student {"
                + " studentId=" + studentId
                + ", name='" + name + '\''
                + ", course='" + course + '\''
                + ", year=" + year
                + " }";
    }
}
