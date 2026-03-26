package com.studentdi.annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {

    public static void main(String[] args) {

        // Load the Spring IoC container using Java Annotation configuration
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("=== Annotation Configuration Demo ===\n");

        Student student = context.getBean(Student.class);

        System.out.println("Constructor + Setter Injection (Annotation-based):");
        System.out.println(student);

        context.close();
    }
}
