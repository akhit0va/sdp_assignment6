package strategy;

import java.util.Map;
import java.util.Objects;

public class PayByPayPal implements PayStrategy {
    private static final Map<String, Integer> MOCK_BALANCES = Map.of(
        "alice@example.com", 1000,
        "bob@example.com", 50
    );

    private final String email;
    private final String password;
    private boolean signedIn = false;
    private int balance = 0;

    public PayByPayPal(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void collectPaymentDetails() {
        System.out.println("Authenticating PayPal user: " + email);
        Integer bal = MOCK_BALANCES.get(email);
        if (bal != null && Objects.equals(password, "secret")) {
            signedIn = true;
            balance = bal;
            System.out.println("PayPal authentication successful.");
        } else {
            signedIn = false;
            System.out.println("PayPal authentication failed.");
        }
    }

    @Override
    public boolean pay(int amount) {
        System.out.printf("Paying %d via PayPal...%n", amount);
        if (!signedIn) {
            System.out.println("Not signed in. Cannot pay.");
            return false;
        }
        if (balance < amount) {
            System.out.println("PayPal payment failed: insufficient funds.");
            return false;
        }
        System.out.println("PayPal payment successful.");
        return true;
    }
}
