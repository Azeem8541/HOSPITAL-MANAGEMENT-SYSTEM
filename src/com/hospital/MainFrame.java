package com.hospital;

import javax.swing.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Hospital Management System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JButton patientBtn = new JButton("Patients");
        patientBtn.setBounds(100, 30, 200, 30);
        add(patientBtn);

        JButton doctorBtn = new JButton("Doctors");
        doctorBtn.setBounds(100, 80, 200, 30);
        add(doctorBtn);

        JButton appointmentBtn = new JButton("Appointments");
        appointmentBtn.setBounds(100, 130, 200, 30);
        add(appointmentBtn);

        patientBtn.addActionListener(e -> new PatientPanel());
        doctorBtn.addActionListener(e -> new DoctorPanel());
        appointmentBtn.addActionListener(e -> new AppointmentPanel());

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
