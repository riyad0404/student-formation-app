package com.example.sfapp.dao;

import com.example.sfapp.db.Database;
import com.example.sfapp.model.Formation;

import java.sql.*;
import java.util.*;

public class FormationDAO {
    public static List<Formation> findAll() {
        List<Formation> res = new ArrayList<>();
        String sql = "SELECT id, name FROM Formation ORDER BY name";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                res.add(new Formation(rs.getString("id"), rs.getString("name")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return res;
    }

    public static double computeAverageForFormation(String formationId) {
        String sql = "SELECT AVG(moyenne) AS avgm FROM Student WHERE formation_id=?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, formationId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble("avgm") : 0.0;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0.0;
    }
}