package com.gym.tests;

import com.gym.models.User;
import com.gym.services.UserService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    @Test
    void canRegisterAndLogin() {
        UserService svc = new UserService();
        String u = "testuser_" + System.nanoTime();
        var created = svc.register(u, "pass123", "e@x.com", "555-1111", "1 Road", "Member");
        assertNotNull(created);
        var logged = svc.login(u, "pass123");
        assertNotNull(logged);
        assertEquals("Member", logged.getRole());
    }
}
