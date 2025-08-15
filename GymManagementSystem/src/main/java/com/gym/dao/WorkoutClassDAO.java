package com.gym.dao;

import com.gym.models.WorkoutClass;
import com.gym.utils.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkoutClassDAO {

    public WorkoutClass create(WorkoutClass c) {
        String sql = "INSERT INTO workout_classes(type,description,trainer_id) VALUES(?,?,?) RETURNING class_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getType());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getTrainerId());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c.setClassId(rs.getInt(1));
                    Logger.info("Workout class created id=" + c.getClassId());
                    return c;
                }
            }
        } catch (SQLException e) {
            Logger.error("Create class failed", e);
        }
        return null;
    }

    public boolean update(WorkoutClass c) {
        String sql = "UPDATE workout_classes SET type=?, description=?, trainer_id=? WHERE class_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getType());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getTrainerId());
            ps.setInt(4, c.getClassId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.error("Update class failed", e);
        }
        return false;
    }

    public boolean delete(int classId) {
        String sql = "DELETE FROM workout_classes WHERE class_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, classId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            Logger.error("Delete class failed", e);
        }
        return false;
    }

    public List<WorkoutClass> listAll() {
        String sql = "SELECT * FROM workout_classes ORDER BY class_id";
        List<WorkoutClass> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            Logger.error("listAll classes failed", e);
        }
        return list;
    }

    public List<WorkoutClass> listByTrainer(int trainerId) {
        String sql = "SELECT * FROM workout_classes WHERE trainer_id=? ORDER BY class_id";
        List<WorkoutClass> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, trainerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            Logger.error("listByTrainer failed", e);
        }
        return list;
    }

    private WorkoutClass map(ResultSet rs) throws SQLException {
        return new WorkoutClass(
                rs.getInt("class_id"),
                rs.getString("type"),
                rs.getString("description"),
                rs.getInt("trainer_id")
        );
    }
}
