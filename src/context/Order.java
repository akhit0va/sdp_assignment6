package context;

import strategy.PayStrategy;

public class Order {
    private int totalCost;
    private boolean closed;

    public Order() {
        totalCost = 0;
        closed = false;
    }

    public void addItem(int price) {
        if (closed) throw new IllegalStateException("Cannot modify closed order");
        if (price < 0) throw new IllegalArgumentException("Price must be non-negative");
        totalCost += price;
    }

    public int getTotalCost() { return totalCost; }
    public boolean isClosed() { return closed; }

    public boolean processOrder(PayStrategy strategy) {
        strategy.collectPaymentDetails();
        boolean success = strategy.pay(totalCost);
        if (success) closed = true;
        return success;
    }
}
