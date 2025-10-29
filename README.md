# Strategy Pattern — Payment Example (Report)

## 1. Project summary
This Java project demonstrates the **Strategy** design pattern through a simple payment system.
`Order` (context) delegates the payment process to different strategies that implement `PayStrategy`.

## 2. Structure and responsibilities
- **PayStrategy** — interface defining two methods: `collectPaymentDetails()` and `pay(int amount)`.
- **PayByCreditCard** — concrete strategy for credit card payments.
- **PayByPayPal** — concrete strategy for PayPal payments.
- **CreditCard** — model class representing card data and balance.
- **Order** — context that stores items and delegates payment to a strategy.
- **App** — main class for demonstration.

## 3. Clean Code principles applied
- Small, single-purpose classes.
- Meaningful names and clear interfaces.
- Constructor injection for easy testing.
- No duplicate logic, simple and maintainable.

## 4. Execution flow
1. `Order` adds items (accumulating total cost).
2. A payment strategy is created and injected (`PayByCreditCard` or `PayByPayPal`).
3. `Order.processOrder(strategy)` triggers strategy methods.
4. Strategy performs the payment and returns success/failure.

## 5. Compilation and run
```bash
javac -d out src/**/*.java
java -cp out App
```

## 6. Example output
```
Order total: 350
Using credit card: **** **** **** 5678
Paying 350 via Credit Card...
Credit card payment successful.
Payment result: true
Order closed: true
```

## 7. Summary
- Demonstrates Strategy pattern: separate payment logic from `Order`.
- Complies with Open/Closed principle.
- Each strategy is replaceable at runtime.
- Easy to extend by adding new strategies.
