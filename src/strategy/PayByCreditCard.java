package strategy;

import model.CreditCard;

public class PayByCreditCard implements PayStrategy {
    private final CreditCard card;

    public PayByCreditCard(CreditCard card) {
        this.card = card;
    }

    @Override
    public void collectPaymentDetails() {
        System.out.println("Using credit card: **** **** **** " + last4());
    }

    @Override
    public boolean pay(int amount) {
        System.out.printf("Paying %d via Credit Card...%n", amount);
        boolean success = card.charge(amount);
        if (success) {
            System.out.println("Credit card payment successful.");
        } else {
            System.out.println("Credit card payment failed: insufficient funds.");
        }
        return success;
    }

    private String last4() {
        String num = card.getNumber();
        return num.length() >= 4 ? num.substring(num.length() - 4) : num;
    }
}
