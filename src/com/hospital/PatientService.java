package com.hospital;

import java.sql.*;

public class PatientService {
    public static void addPatient(String name, int age, String gender) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO patients(name, age, gender) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
