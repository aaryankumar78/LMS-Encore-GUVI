package com.smartlms.model;

public class Admin extends User {
    public Admin(long id, String name, String email, String passwordHash) {
        super(id, name, email, passwordHash, "ADMIN");
    }

    @Override public String getDashboardGreeting() {
        return "Welcome to the admin panel, " + getName() + ".";
    }

    @Override public String getDashboardPath() { return "/admin/courses"; }
}
