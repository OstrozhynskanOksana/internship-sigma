package buildergof;

import java.util.Map;

public class OrderBuilder implements Builder {
    private Order order;

    @Override
    public void reset() {
        order = new Order();

    }

    @Override
    public void setItems(String items, Long amount) {
        order.setItems(Map.of(items, amount));
    }

    @Override
    public void setDelivery(Delivery delivery) {
        order.setDelivery(delivery);
    }

    @Override
    public void setPaymentMethod(PaymentMethod payment) {
        order.setPaymentMethod(payment);

    }

    @Override
    public void setPackage(Package p) {
        order.setPackage(p);

    }

    public Order getProduct() {
        this.reset();
        return order;
    }
}
