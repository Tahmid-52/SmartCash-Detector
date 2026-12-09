package com.smartcash;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("SmartCash Detector - Owner Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 15));

        JLabel titleLabel = new JLabel("SMARTCASH DETECTOR");
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        loginButton = new JButton("Login");

        panel.add(titleLabel);
        panel.add(new JLabel(""));

        panel.add(usernameLabel);
        panel.add(usernameField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(new JLabel(""));
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> checkLogin());

        // Press Enter in Username to move to Password
        usernameField.addActionListener(e -> passwordField.requestFocusInWindow());

        // Press Enter in Password to perform Login
        passwordField.addActionListener(e -> checkLogin());

        // Automatically focus Username when window opens
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                usernameField.requestFocusInWindow();
            }
        });
    }

    private void checkLogin() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("owner") && password.equals("1234")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful! Welcome Owner."
            );

            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Incorrect Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            usernameField.requestFocusInWindow();
        }
    }
}