package com.smartcash;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame {

    private JLabel totalTransactionsValue;
    private JLabel customerPaymentValue;
    private JLabel changeReturnedValue;
    private JLabel netCashValue;

    public DashboardFrame() {

        setTitle("SmartCash Detector - Dashboard");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("SMARTCASH DETECTOR");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setHorizontalAlignment(JLabel.CENTER);

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(new GridLayout(2, 2, 15, 15));

        totalTransactionsValue = new JLabel("0");
        customerPaymentValue = new JLabel("BDT 0.00");
        changeReturnedValue = new JLabel("BDT 0.00");
        netCashValue = new JLabel("BDT 0.00");

        summaryPanel.add(
                createCard("Total Transactions", totalTransactionsValue)
        );

        summaryPanel.add(
                createCard("Customer Payment", customerPaymentValue)
        );

        summaryPanel.add(
                createCard("Change Returned", changeReturnedValue)
        );

        summaryPanel.add(
                createCard("Net Cash Received", netCashValue)
        );

        mainPanel.add(summaryPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton historyButton = new JButton("Transaction History");
        JButton transactionButton = new JButton("New Transaction");
        JButton reportButton = new JButton("Daily Report");
        JButton videoButton = new JButton("Video Input");

        buttonPanel.add(historyButton);
        buttonPanel.add(reportButton);
        buttonPanel.add(videoButton);
        buttonPanel.add(transactionButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        historyButton.addActionListener(e -> {
            HistoryFrame historyFrame = new HistoryFrame();
            historyFrame.setVisible(true);
        });

        reportButton.addActionListener(e -> {
            ReportFrame reportFrame = new ReportFrame();
            reportFrame.setVisible(true);
        });

        videoButton.addActionListener(e -> {
            VideoFrame videoFrame = new VideoFrame();
            videoFrame.setVisible(true);
        });

        transactionButton.addActionListener(e -> {
            TransactionFrame transactionFrame = new TransactionFrame();
            transactionFrame.setVisible(true);
        });

        add(mainPanel);

        refreshDashboard();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                refreshDashboard();
            }
        });
    }

    private JPanel createCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel();
        card.setLayout(new GridLayout(2, 1));

        card.setBorder(
                BorderFactory.createLineBorder(Color.GRAY)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valueLabel.setHorizontalAlignment(JLabel.CENTER);

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }

    private void refreshDashboard() {

        int totalTransactions =
                TransactionManager.getTransactions().size();

        double totalPayment = 0;
        double totalChange = 0;
        double totalNetCash = 0;

        for (Transaction transaction :
                TransactionManager.getTransactions()) {

            totalPayment += transaction.getCustomerPayment();

            totalChange += transaction.getChangeReturned();

            totalNetCash += transaction.getNetCashReceived();
        }

        totalTransactionsValue.setText(
                String.valueOf(totalTransactions)
        );

        customerPaymentValue.setText(
                String.format("BDT %.2f", totalPayment)
        );

        changeReturnedValue.setText(
                String.format("BDT %.2f", totalChange)
        );

        netCashValue.setText(
                String.format("BDT %.2f", totalNetCash)
        );
    }
}