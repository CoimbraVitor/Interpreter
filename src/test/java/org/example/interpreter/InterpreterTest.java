package org.example.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterpreterTest {
    @Test
    void interpretsAndRule() {
        DiscountExpression rule = new AndExpression(
                new VipCustomerExpression(),
                new PurchaseGreaterThanExpression(100.0)
        );

        assertTrue(rule.interpret(new PurchaseContext("vip", 150.0)));
        assertFalse(rule.interpret(new PurchaseContext("vip", 80.0)));
    }

    @Test
    void interpretsOrRule() {
        DiscountExpression rule = new OrExpression(
                new VipCustomerExpression(),
                new PurchaseGreaterThanExpression(300.0)
        );

        assertTrue(rule.interpret(new PurchaseContext("comum", 350.0)));
        assertTrue(rule.interpret(new PurchaseContext("vip", 50.0)));
        assertFalse(rule.interpret(new PurchaseContext("comum", 100.0)));
    }
}
