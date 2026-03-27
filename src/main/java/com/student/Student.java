package com.student;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("2400030620")
    private long studentId;

    @Value("Reshma")
    private String name;

    @Value("FSAD")
    private String course;

    @Value("2")
    private int year;

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year: " + year);
    }
}