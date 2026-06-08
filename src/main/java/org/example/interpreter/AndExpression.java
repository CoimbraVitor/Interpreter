package org.example.interpreter;

public class AndExpression implements DiscountExpression {
    private final DiscountExpression left;
    private final DiscountExpression right;

    public AndExpression(DiscountExpression left, DiscountExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(PurchaseContext context) {
        return left.interpret(context) && right.interpret(context);
    }
}
