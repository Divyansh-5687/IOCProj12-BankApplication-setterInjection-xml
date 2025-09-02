// File: com/ssp/bank/Bank.java
package com.ssp.bank;

public class Bank {
    private String bankName;
    private String ifscCode;
    private String bankAddress;

    // Setters
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }
    public void setBankAddress(String bankAddress) {
        this.bankAddress = bankAddress;
    }

    public void displayBankDetails() {
        System.out.println("Bank Details:");
        System.out.println("Bank Name   : " + bankName);
        System.out.println("IFSC Code   : " + ifscCode);
        System.out.println("Bank Address: " + bankAddress);
    }

    @Override
    public String toString() {
        return "Bank [bankName=" + bankName + ", ifscCode=" + ifscCode + ", bankAddress=" + bankAddress + "]";
    }
}
