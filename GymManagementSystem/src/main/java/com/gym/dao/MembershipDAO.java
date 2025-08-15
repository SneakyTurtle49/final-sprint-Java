package com.gym.dao;

import com.gym.models.Membership;
import com.gym.utils.Logger;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembershipDAO {

    public Membership create(Membership m) {
        String sql = "INSERT INTO memberships(type,description,cost,member_id) VALUES(?,?,?,?) RETURNING membership_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getType());
            ps.setString(2, m.getDescription());
            ps.setBigDecimal(3, m.getCost());
            ps.setInt(4, m.getMemberId());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    m.setMembershipId(rs.getInt(1));
                    Logger.info("Membership created for member " + m.getMemberId());
                    return m;
                }
            }
        } catch (SQLException e) {
            Logger.error("Create membership failed", e);
        }
        return null;
    }

    public List<Membership> findByMemberId(int memberId) {
        String sql = "SELECT * FROM memberships WHERE member_id=? ORDER BY membership_id";
        List<Membership> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            Logger.error("findByMemberId failed", e);
        }
        return list;
    }

    public BigDecimal totalRevenue() {
        String sql = "SELECT COALESCE(SUM(cost),0) FROM memberships";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getBigDecimal(1);
        } catch (SQLException e) {
            Logger.error("totalRevenue failed", e);
        }
        return BigDecimal.ZERO;
    }

    public List<Membership> findAll() {
        String sql = "SELECT * FROM memberships ORDER BY membership_id";
        List<Membership> out = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
        } catch (SQLException e) {
            Logger.error("findAll memberships failed", e);
        }
        return out;
    }

    private Membership map(ResultSet rs) throws SQLException {
        return new Membership(
                rs.getInt("membership_id"),
                rs.getString("type"),
                rs.getString("description"),
                rs.getBigDecimal("cost"),
                rs.getInt("member_id")
        );
    }
}
