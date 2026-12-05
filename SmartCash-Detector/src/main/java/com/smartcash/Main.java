package com.smartcash;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        TransactionManager.loadTransactions();

        SwingUtilities.invokeLater(() -> {

            LoginFrame login = new LoginFrame();
            login.setVisible(true);

        });
    }
}