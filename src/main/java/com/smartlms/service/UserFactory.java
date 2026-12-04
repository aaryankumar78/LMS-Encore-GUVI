package com.smartlms.service;

import com.smartlms.model.Admin;
import com.smartlms.model.Student;
import com.smartlms.model.User;

public final class UserFactory {
    private UserFactory() {}

    public static User create(long id, String name, String email, String passwordHash, String role) {
        if ("ADMIN".equalsIgnoreCase(role)) return new Admin(id, name, email, passwordHash);
        return new Student(id, name, email, passwordHash);
    }
}
