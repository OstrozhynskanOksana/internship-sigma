package adaptergof;

import java.math.BigDecimal;

public class Checkout {
    private final PaymentGateway gateway;

    public Checkout(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void makeRefund(BigDecimal amount){
        BigDecimal refunded = gateway.refund(amount);
        Status status = gateway.getStatus();
        System.out.println("Refunded: " + refunded + ", status: " + status);
    }
}
