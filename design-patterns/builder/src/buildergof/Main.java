package buildergof;

import java.util.Map;

public class Main {
    static void main() {
        Director director = new Director();

        OrderBuilder orderBuilder = new OrderBuilder();
        director.makeCardPaymentOrder(orderBuilder, Map.of("phone", 3L));
        Order order = orderBuilder.getProduct();
        System.out.println(order);

        ReceiptBuilder receiptBuilder = new ReceiptBuilder();
        director.makeCardPaymentOrder(receiptBuilder, Map.of("phone", 3L));
        Receipt receipt = receiptBuilder.getProduct();
        System.out.println(receipt);

    }
}
