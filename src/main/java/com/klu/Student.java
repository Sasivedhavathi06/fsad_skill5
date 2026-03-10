package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Rahul";
    private String gender = "Male";

    // Certification object
    @Autowired
    private Certification certification;

    public void display() {

        System.out.println("Student Details");
        System.out.println("-------------------------");
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Gender: " + gender);

        System.out.println();
        System.out.println("Certification Details");
        System.out.println("-------------------------");
        System.out.println("Certification ID: " + certification.getId());
        System.out.println("Certification Name: " + certification.getName());
        System.out.println("Date Of Completion: " + certification.getDateOfCompletion());
    }
}