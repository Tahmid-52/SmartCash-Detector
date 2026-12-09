package com.smartcash;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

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

        summaryPanel.add(createCard("Total Transactions", "0"));
        summaryPanel.add(createCard("Customer Payment", "৳0.00"));
        summaryPanel.add(createCard("Change Returned", "৳0.00"));
        summaryPanel.add(createCard("Net Cash Received", "৳0.00"));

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
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel();
        card.setLayout(new GridLayout(2, 1));

        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valueLabel.setHorizontalAlignment(JLabel.CENTER);

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }
}