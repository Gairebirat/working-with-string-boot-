package com.example.demo;

public class Inheritance {
public static void main(String[] args) {
        // Create object of Child class
        Student s1 = new Student("Birat", 17, "Diploma in Software Engineering");
        s1.displayInfo();    // method from parent
        s1.displayCourse();  // method from child
    }
}

// Parent class
class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// Child class
class Student extends Person {
    private String course;

    public Student(String name, int age, String course) {
        super(name, age); // call parent constructor
        this.course = course;
    }

    public void displayCourse() {
        System.out.println("Course: " + course);
    }
}
