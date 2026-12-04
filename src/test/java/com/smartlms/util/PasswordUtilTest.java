package com.smartlms.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PasswordUtilTest {
    @Test void hashCanBeVerified() {
        String hash = PasswordUtil.hash("StrongPass@123");
        assertNotEquals("StrongPass@123", hash);
        assertTrue(PasswordUtil.verify("StrongPass@123", hash));
    }
    @Test void wrongPasswordIsRejected() {
        String hash = PasswordUtil.hash("StrongPass@123");
        assertFalse(PasswordUtil.verify("WrongPass@123", hash));
    }
    @Test void malformedHashIsRejected() {
        assertFalse(PasswordUtil.verify("anything", "not-a-valid-hash"));
    }
}
