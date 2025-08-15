package com.gym.services;

import com.gym.dao.MembershipDAO;
import com.gym.models.Membership;

import java.math.BigDecimal;
import java.util.List;

public class MembershipService {
    private final MembershipDAO dao = new MembershipDAO();

    public Membership purchaseMembership(int memberId, String type, String description, BigDecimal cost) {
        Membership m = new Membership(null, type, description, cost, memberId);
        return dao.create(m);
    }

    public List<Membership> getMemberMemberships(int memberId) {
        return dao.findByMemberId(memberId);
    }

    public BigDecimal totalRevenue() { return dao.totalRevenue(); }

    public List<Membership> listAll() { return dao.findAll(); }
}
