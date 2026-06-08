package org.example.interpreter;

public class PurchaseGreaterThanExpression implements DiscountExpression {
    private final double minimumAmount;

    public PurchaseGreaterThanExpression(double minimumAmount) {
        this.minimumAmount = minimumAmount;
    }

    @Override
    public boolean interpret(PurchaseContext context) {
        return context.getAmount() > minimumAmount;
    }
}
