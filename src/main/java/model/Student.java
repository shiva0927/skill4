package model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("201")
    private int studentId;

    @Value("Alex")
    private String name;

    @Value("AI")
    private String course;

    @Value("2")
    private int year;

    public void display() {
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}
