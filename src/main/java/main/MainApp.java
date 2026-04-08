package main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import model.Student;

public class MainApp {

    public static void main(String[] args) {

        // Load Spring XML configuration
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get bean using constructor injection
        Student s1 = (Student) context.getBean("student1");
        s1.display();

        // Get bean using setter injection
        Student s2 = (Student) context.getBean("student2");
        s2.display();
    }
}