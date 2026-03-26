package com.studentdi.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {

    public static void main(String[] args) {

        // Load the Spring IoC container using XML configuration
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("=== XML Configuration Demo ===\n");

        // --- Constructor Injection Bean ---
        Student constructorStudent = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injection:");
        System.out.println(constructorStudent);

        System.out.println();

        // --- Setter Injection Bean ---
        Student setterStudent = (Student) context.getBean("studentSetter");
        System.out.println("Setter Injection:");
        System.out.println(setterStudent);

        ((ClassPathXmlApplicationContext) context).close();
    }
}
