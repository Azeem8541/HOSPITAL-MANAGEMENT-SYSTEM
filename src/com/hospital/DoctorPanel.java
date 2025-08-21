package com.hospital;

import javax.swing.*;
import java.sql.*;

public class DoctorPanel extends JFrame {
    public DoctorPanel() {
        setTitle("Doctors List");
        setSize(400, 300);
        JTextArea textArea = new JTextArea();
        add(new JScrollPane(textArea));

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM doctors";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String specialization = rs.getString("specialization");
                textArea.append(id + " - " + name + " - " + specialization + "\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}
