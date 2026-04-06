package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {

    LoginService loginService = new LoginService();

    @Test
    void testValidLogin() {
        assertTrue(loginService.login("admin", "1234"));
    }

    @Test
    void testInvalidUsername() {
        assertFalse(loginService.login("user", "1234"));
    }

    @Test
    void testInvalidPassword() {
        assertFalse(loginService.login("admin", "wrong"));
    }

    @Test
    void testBothInvalid() {
        assertFalse(loginService.login("user", "wrong"));
    }

    @Test
    void testNullValues() {
        assertFalse(loginService.login(null, null));
    }
}