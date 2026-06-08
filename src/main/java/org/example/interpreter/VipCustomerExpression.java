package org.example.interpreter;

public class VipCustomerExpression implements DiscountExpression {
    @Override
    public boolean interpret(PurchaseContext context) {
        return "vip".equalsIgnoreCase(context.getCustomerType());
    }
}
