package com.gym.tests;

import com.gym.models.Merch;
import com.gym.services.MerchService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MerchServiceTest {
    @Test
    void canAddItem() {
        MerchService svc = new MerchService();
        Merch m = svc.addItem("Water Bottle", "Drinkware", BigDecimal.valueOf(9.99), 10);
        // assertNotNull(m);
    }
}
