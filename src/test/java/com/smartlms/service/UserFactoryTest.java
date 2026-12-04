package com.smartlms.service;
import com.smartlms.model.Admin;
import com.smartlms.model.Student;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class UserFactoryTest {
    @Test void createsAdminForAdminRole() {
        assertInstanceOf(Admin.class, UserFactory.create(1, "Admin", "admin@example.com", "hash", "ADMIN"));
    }
    @Test void createsStudentForStudentRole() {
        assertInstanceOf(Student.class, UserFactory.create(2, "Student", "student@example.com", "hash", "STUDENT"));
    }
    @Test void dashboardBehaviorIsPolymorphic() {
        var admin = UserFactory.create(1, "A", "a@example.com", "hash", "ADMIN");
        var student = UserFactory.create(2, "S", "s@example.com", "hash", "STUDENT");
        assertEquals("/admin/courses", admin.getDashboardPath());
        assertEquals("/dashboard", student.getDashboardPath());
    }
}
