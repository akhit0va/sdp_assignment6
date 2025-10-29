import context.Order;
import model.CreditCard;
import strategy.PayByCreditCard;
import strategy.PayByPayPal;

public class App {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(200);
        order.addItem(150);
        System.out.println("Order total: " + order.getTotalCost());

        CreditCard card = new CreditCard("1234567812345678", "12/26", "123", 500);
        PayByCreditCard ccStrategy = new PayByCreditCard(card);
        boolean result1 = order.processOrder(ccStrategy);
        System.out.println("Payment result: " + result1);
        System.out.println("Order closed: " + order.isClosed());

        if (!order.isClosed()) {
            PayByPayPal ppStrategy = new PayByPayPal("alice@example.com", "secret");
            boolean result2 = order.processOrder(ppStrategy);
            System.out.println("Payment result: " + result2);
            System.out.println("Order closed: " + order.isClosed());
        }
    }
}
