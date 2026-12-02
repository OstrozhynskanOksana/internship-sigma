package buildergof;

import java.util.Map;

public class ReceiptBuilder implements Builder {
    private Receipt receipt;

    @Override
    public void reset() {
        receipt = new Receipt();

    }

    @Override
    public void setItems(String items, Long amount) {
        receipt.setItems(Map.of(items, amount));
    }

    @Override
    public void setDelivery(Delivery delivery) {
        receipt.setDelivery(delivery);
    }

    @Override
    public void setPaymentMethod(PaymentMethod payment) {
        receipt.setPaymentMethod(payment);

    }

    @Override
    public void setPackage(Package p) {
        receipt.setPackage(p);

    }

    public Receipt getProduct() {
        this.reset();
        return receipt;
    }

}
