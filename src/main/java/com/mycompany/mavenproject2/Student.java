/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author Admin
 */

// Student.java
public class Student {
    String id;
    String name;
    double marks;
    String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = getRank(marks);
    }

    private String getRank(double marks) {
        if (marks < 5.0) return "Fail";
        else if (marks < 6.5) return "Medium";
        else if (marks < 7.5) return "Good";
        else if (marks < 9.0) return "Very Good";
        else return "Excellent";
    }

    public void updateRank() {
        this.rank = getRank(this.marks);
    }

    public void display() {
        System.out.printf("%-10s %-20s %-10.2f %-10s\n", id, name, marks, rank);
    }
}
