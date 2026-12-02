package buildergof;

public interface Builder {
    void reset();
    void setItems(String items, Long amount);
    void setDelivery(Delivery delivery);
    void setPaymentMethod(PaymentMethod payment);
    void setPackage(Package p);

}
