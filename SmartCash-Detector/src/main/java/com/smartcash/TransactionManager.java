package com.smartcash;

import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;

public class TransactionManager {

    private static ArrayList<Transaction> transactions =
            new ArrayList<>();

    private static final String FILE_NAME = "transactions.csv";

    public static void addTransaction(Transaction transaction) {

        transactions.add(transaction);
        saveTransactions();
    }

    public static ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public static void saveTransactions() {

        try (BufferedWriter writer =
                     Files.newBufferedWriter(
                             Paths.get(FILE_NAME))) {

            writer.write("Payment,Change,DateTime");
            writer.newLine();

            for (Transaction transaction : transactions) {

                writer.write(
                        transaction.getCustomerPayment() + "," +
                                transaction.getChangeReturned() + "," +
                                transaction.getTransactionTime()
                );

                writer.newLine();
            }

            System.out.println("Transactions saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }

    public static void loadTransactions() {

        transactions.clear();

        Path filePath = Paths.get(FILE_NAME);

        if (!Files.exists(filePath)) {
            return;
        }

        try (BufferedReader reader =
                     Files.newBufferedReader(filePath)) {

            String line;

            reader.readLine(); // Skip CSV header

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    double payment = Double.parseDouble(data[0]);
                    double change = Double.parseDouble(data[1]);

                    LocalDateTime dateTime =
                            LocalDateTime.parse(data[2]);

                    Transaction transaction =
                            new Transaction(payment, change, dateTime);

                    transactions.add(transaction);
                }
            }

            System.out.println("Transactions loaded successfully.");

        } catch (Exception e) {

            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }
}