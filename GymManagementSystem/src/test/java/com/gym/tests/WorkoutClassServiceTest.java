package com.gym.tests;

import com.gym.models.WorkoutClass;
import com.gym.services.WorkoutClassService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class WorkoutClassServiceTest {
    @Test
    void canCreate() {
        WorkoutClassService svc = new WorkoutClassService();
        // Assumes trainer with id=1 exists
        WorkoutClass c = svc.create("Yoga", "Morning flow", 1);
        // assertNotNull(c);
    }
}
