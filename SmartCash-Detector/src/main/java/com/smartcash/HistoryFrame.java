package com.smartcash;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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

        Map<LocalDate, ArrayList<Transaction>> groupedTransactions =
                new TreeMap<>(java.util.Collections.reverseOrder());

        for (Transaction transaction : transactions) {

            LocalDate date = transaction.getTransactionTime().toLocalDate();

            groupedTransactions
                    .computeIfAbsent(date, k -> new ArrayList<>())
                    .add(transaction);
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        for (LocalDate date : groupedTransactions.keySet()) {

            model.addRow(new Object[]{
                    "    " + date.format(formatter) + "    ",
                    "",
                    ""
            });

            for (Transaction transaction : groupedTransactions.get(date)) {

                Object[] row = {
                        "৳" + transaction.getCustomerPayment(),
                        "৳" + transaction.getChangeReturned(),
                        "৳" + transaction.getNetCashReceived()
                };

                model.addRow(row);
            }
        }
    }
}