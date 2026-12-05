package com.smartcash;

import java.time.LocalDateTime;

public class Transaction {

    private double customerPayment;
    private double changeReturned;
    private double netCashReceived;
    private LocalDateTime transactionTime;

    public Transaction(double customerPayment, double changeReturned) {

        this.customerPayment = customerPayment;
        this.changeReturned = changeReturned;

        this.netCashReceived = customerPayment - changeReturned;

        this.transactionTime = LocalDateTime.now();
    }

    public double getCustomerPayment() {
        return customerPayment;
    }

    public double getChangeReturned() {
        return changeReturned;
    }

    public double getNetCashReceived() {
        return netCashReceived;
    }

    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }
}