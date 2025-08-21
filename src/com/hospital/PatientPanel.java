package com.hospital;

import javax.swing.*;

public class PatientPanel extends JFrame {
    public PatientPanel() {
        setTitle("Add Patient");
        setSize(300, 300);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(100, 20, 150, 25);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(20, 60, 80, 25);
        JTextField ageField = new JTextField();
        ageField.setBounds(100, 60, 150, 25);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(20, 100, 80, 25);
        JTextField genderField = new JTextField();
        genderField.setBounds(100, 100, 150, 25);

        JButton addButton = new JButton("Add");
        addButton.setBounds(100, 140, 100, 30);

        add(nameLabel); add(nameField);
        add(ageLabel); add(ageField);
        add(genderLabel); add(genderField);
        add(addButton);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderField.getText();
            PatientService.addPatient(name, age, gender);
            JOptionPane.showMessageDialog(null, "Patient Added Successfully!");
        });

        setVisible(true);
    }
}
