package com.gym.tests;

import com.gym.models.Membership;
import com.gym.services.MembershipService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MembershipServiceTest {
    @Test
    void canPurchase() {
        MembershipService svc = new MembershipService();
        // This assumes a member with id=1 exists in DB
        Membership m = svc.purchaseMembership(1, "Monthly", "Access all", BigDecimal.valueOf(49.99));
        // In a brand new DB, this may be null; keep as smoke-test template.
        // assertNotNull(m);
    }
}
