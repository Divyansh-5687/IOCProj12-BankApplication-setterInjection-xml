// File: com/ssp/bank/Customer.java
package com.ssp.bank;

public class Customer {
    private String customerName;
    private String customerAddress;
    private double balance;
    private Bank bank;   // HAS-A

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public void setBank(Bank bank) {
        this.bank = bank;
    }

    // Methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void displayCustomerDetails() {
        System.out.println("\nCustomer Details:");
        System.out.println("Customer Name   : " + customerName);
        System.out.println("Customer Address: " + customerAddress);
        System.out.println("Balance         : " + balance);
        bank.displayBankDetails();
    }
}
