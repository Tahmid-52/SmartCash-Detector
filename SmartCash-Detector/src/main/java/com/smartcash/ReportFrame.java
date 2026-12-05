package com.smartcash;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class ReportFrame extends JFrame {

    private JLabel totalTransactionsLabel;
    private JLabel totalPaymentLabel;
    private JLabel totalChangeLabel;
    private JLabel netCashLabel;

    public ReportFrame() {

        setTitle("SmartCash Detector - Daily Report");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel heading = new JLabel("TODAY'S REPORT");

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        heading.setHorizontalAlignment(JLabel.CENTER);

        totalTransactionsLabel = new JLabel();
        totalPaymentLabel = new JLabel();
        totalChangeLabel = new JLabel();
        netCashLabel = new JLabel();

        panel.add(heading);
        panel.add(totalTransactionsLabel);
        panel.add(totalPaymentLabel);
        panel.add(totalChangeLabel);
        panel.add(netCashLabel);

        add(panel);

        generateReport();
    }

    private void generateReport() {

        int count = 0;

        double totalPayment = 0;
        double totalChange = 0;
        double totalNetCash = 0;

        for (Transaction transaction :
                TransactionManager.getTransactions()) {

            if (transaction.getTransactionTime()
                    .toLocalDate().equals(LocalDate.now())) {

                count++;

                totalPayment += transaction.getCustomerPayment();

                totalChange += transaction.getChangeReturned();

                totalNetCash += transaction.getNetCashReceived();
            }
        }

        totalTransactionsLabel.setText(
                "Total Transactions: " + count
        );

        totalPaymentLabel.setText(
                String.format("Total Customer Payment: ৳%.2f", totalPayment)
        );

        totalChangeLabel.setText(
                String.format("Total Change Returned: ৳%.2f", totalChange)
        );

        netCashLabel.setText(
                String.format("Total Net Cash Received: ৳%.2f", totalNetCash)
        );
    }
}