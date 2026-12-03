package adaptergof;

import java.math.BigDecimal;

public class OrderService {
    private final PaymentGateway gateway;

    public OrderService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void pay(BigDecimal amount){
        BigDecimal paid = gateway.pay(amount);
        Status status = gateway.getStatus();
        System.out.println("Paid: " + paid + ", status: " + status);
    }
}
