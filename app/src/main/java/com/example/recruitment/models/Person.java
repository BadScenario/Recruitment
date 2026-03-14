package com.example.recruitment.models;

public class Person {
    public String firstName;
    public String lastName;
    public int age;
    public String role;

    public Person(String firstName, String lastName, int age, String position) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.role = position;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " - " +
                age + " лет, " + role;
    }
}
