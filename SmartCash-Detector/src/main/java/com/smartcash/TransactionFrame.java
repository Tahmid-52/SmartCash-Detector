package com.smartcash;

import javax.swing.*;
import java.awt.*;

public class TransactionFrame extends JFrame {

    private JTextField paymentField;
    private JTextField changeField;
    private JLabel resultLabel;

    public TransactionFrame() {

        setTitle("SmartCash Detector - Transaction Entry");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titleLabel = new JLabel("NEW TRANSACTION");
        JLabel paymentLabel = new JLabel("Customer Payment (৳):");
        JLabel changeLabel = new JLabel("Change Returned (৳):");

        paymentField = new JTextField();
        changeField = new JTextField();

        JButton calculateButton = new JButton("Calculate");
        resultLabel = new JLabel("Net Cash Received: ৳0.00");

        panel.add(titleLabel);
        panel.add(new JLabel(""));

        panel.add(paymentLabel);
        panel.add(paymentField);

        panel.add(changeLabel);
        panel.add(changeField);

        panel.add(calculateButton);
        panel.add(resultLabel);

        add(panel);

        calculateButton.addActionListener(e -> calculateTransaction());
    }

    private void calculateTransaction() {

        try {

            double payment = Double.parseDouble(paymentField.getText());
            double change = Double.parseDouble(changeField.getText());

            if (payment <= 0 || change < 0 || change > payment) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid amounts!"
                );

                return;
            }

            Transaction transaction = new Transaction(payment, change);
            TransactionManager.addTransaction(transaction);

            resultLabel.setText(
                    String.format("Net Cash Received: ৳%.2f",
                            transaction.getNetCashReceived())
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter numbers only!"
            );
        }
    }
}