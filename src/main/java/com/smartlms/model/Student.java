package com.smartlms.model;

public class Student extends User {
    public Student(long id, String name, String email, String passwordHash) {
        super(id, name, email, passwordHash, "STUDENT");
    }

    @Override public String getDashboardGreeting() {
        return "Keep learning, " + getName() + "!";
    }

    @Override public String getDashboardPath() { return "/dashboard"; }
}
