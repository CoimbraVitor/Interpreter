package org.example.interpreter;

public class PurchaseContext {
    private final String customerType;
    private final double amount;

    public PurchaseContext(String customerType, double amount) {
        this.customerType = customerType;
        this.amount = amount;
    }

    public String getCustomerType() {
        return customerType;
    }

    public double getAmount() {
        return amount;
    }
}
