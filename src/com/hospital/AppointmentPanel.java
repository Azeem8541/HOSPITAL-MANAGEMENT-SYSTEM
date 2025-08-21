package com.hospital;

import javax.swing.*;
import java.sql.*;

public class AppointmentPanel extends JFrame {
    public AppointmentPanel() {
        setTitle("Book Appointment");
        setSize(350, 250);
        setLayout(null);

        JLabel pidLabel = new JLabel("Patient ID:");
        pidLabel.setBounds(20, 20, 100, 25);
        JTextField pidField = new JTextField();
        pidField.setBounds(130, 20, 150, 25);

        JLabel didLabel = new JLabel("Doctor ID:");
        didLabel.setBounds(20, 60, 100, 25);
        JTextField didField = new JTextField();
        didField.setBounds(130, 60, 150, 25);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(20, 100, 150, 25);
        JTextField dateField = new JTextField();
        dateField.setBounds(170, 100, 110, 25);

        JButton bookBtn = new JButton("Book");
        bookBtn.setBounds(100, 150, 100, 30);

        add(pidLabel); add(pidField);
        add(didLabel); add(didField);
        add(dateLabel); add(dateField);
        add(bookBtn);

        bookBtn.addActionListener(e -> {
            int pid = Integer.parseInt(pidField.getText());
            int did = Integer.parseInt(didField.getText());
            String date = dateField.getText();

            try (Connection conn = DBConnection.getConnection()) {
                // Check doctor availability
                String checkQuery = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
                checkStmt.setInt(1, did);
                checkStmt.setString(2, date);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next() && rs.getInt(1) == 0) {
                    String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(query);
                    ps.setInt(1, pid);
                    ps.setInt(2, did);
                    ps.setString(3, date);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Appointment Booked!");
                } else {
                    JOptionPane.showMessageDialog(null, "Doctor Not Available on that Date!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}
