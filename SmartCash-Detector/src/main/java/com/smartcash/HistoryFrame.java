package com.smartcash;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class HistoryFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public HistoryFrame() {

        setTitle("SmartCash Detector - Transaction History");
        setSize(750, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {
                "Customer Payment",
                "Change Returned",
                "Net Cash Received"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        loadTransactions();
    }

    private void loadTransactions() {

        ArrayList<Transaction> transactions =
                TransactionManager.getTransactions();

        for (Transaction transaction : transactions) {

            Object[] row = {
                    "৳" + transaction.getCustomerPayment(),
                    "৳" + transaction.getChangeReturned(),
                    "৳" + transaction.getNetCashReceived()
            };

            model.addRow(row);
        }
    }
}