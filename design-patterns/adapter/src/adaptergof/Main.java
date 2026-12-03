package adaptergof;

import java.math.BigDecimal;

public class Main {
    static void main() {
        ThirdPartyPaymentClient client = new ThirdPartyPaymentClient();
        PaymentGateway gateway = new ThirdPartyPaymentAdapter(client);
        OrderService order = new OrderService(gateway);
        Checkout checkout = new Checkout(gateway);

        order.pay(new BigDecimal("500.43"));
        checkout.makeRefund(new BigDecimal("150.6"));

    }
}
