package com.example.demo;



public class MainApp {
    public static void main(String[] args) {
        // Create object of Person
        Person p1 = new Person("Birat", 17);
        p1.displayInfo();
    }
}

// Class defined in the same file
class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

