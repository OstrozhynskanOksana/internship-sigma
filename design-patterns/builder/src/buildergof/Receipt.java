package buildergof;

import java.util.Map;

public class Receipt {
    private Map<String, Long> items;
    private Delivery delivery;
    private PaymentMethod payment;
    private buildergof.Package p;

    protected Receipt(){}

    public void setItems(Map<String, Long> items) {
        this.items = items;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public void setPaymentMethod(PaymentMethod payment) {
        this.payment = payment;
    }

    public void setPackage(buildergof.Package p) {
        this.p = p;
    }

    public Map<String, Long> getItems() {
        return items;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public PaymentMethod getPaymentMethod() {
        return payment;
    }

    public Package getPackage() {
        return p;
    }
}
