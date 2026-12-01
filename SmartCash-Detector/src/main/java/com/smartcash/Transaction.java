package com.smartcash;

public class Transaction {

    private double customerPayment;
    private double changeReturned;
    private double netCashReceived;

    public Transaction(double customerPayment, double changeReturned) {

        this.customerPayment = customerPayment;
        this.changeReturned = changeReturned;

        this.netCashReceived = customerPayment - changeReturned;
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
}