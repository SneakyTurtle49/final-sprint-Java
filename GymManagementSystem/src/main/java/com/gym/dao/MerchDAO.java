package com.gym.dao;

import com.gym.models.Merch;
import com.gym.utils.Logger;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MerchDAO {

    public Merch create(Merch m) {
        String sql = "INSERT INTO merch(name,type,price,quantity_in_stock) VALUES(?,?,?,?) RETURNING merch_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getType());
            ps.setBigDecimal(3, m.getPrice());
            ps.setInt(4, m.getQuantityInStock());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    m.setMerchId(rs.getInt(1));
                    Logger.info("Merch created id=" + m.getMerchId());
                    return m;
                }
            }
        } catch (SQLException e) {
            Logger.error("Create merch failed", e);
        }
        return null;
    }

    public List<Merch> listAll() {
        String sql = "SELECT * FROM merch ORDER BY merch_id";
        List<Merch> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            Logger.error("listAll merch failed", e);
        }
        return list;
    }

    public BigDecimal totalStockValue() {
        String sql = "SELECT COALESCE(SUM(price * quantity_in_stock),0) FROM merch";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getBigDecimal(1);
        } catch (SQLException e) {
            Logger.error("totalStockValue failed", e);
        }
        return BigDecimal.ZERO;
    }

    private Merch map(ResultSet rs) throws SQLException {
        return new Merch(
                rs.getInt("merch_id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getBigDecimal("price"),
                rs.getInt("quantity_in_stock")
        );
    }
}
