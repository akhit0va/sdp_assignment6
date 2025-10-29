package model;

public final class CreditCard {
    private final String number;
    private final String expiration;
    private final String cvv;
    private int balance;

    public CreditCard(String number, String expiration, String cvv, int balance) {
        this.number = number;
        this.expiration = expiration;
        this.cvv = cvv;
        this.balance = balance;
    }

    public String getNumber() { return number; }
    public String getExpiration() { return expiration; }
    public String getCvv() { return cvv; }
    public int getBalance() { return balance; }

    public boolean charge(int amount) {
        if (amount <= 0) return false;
        if (balance < amount) return false;
        balance -= amount;
        return true;
    }
}
