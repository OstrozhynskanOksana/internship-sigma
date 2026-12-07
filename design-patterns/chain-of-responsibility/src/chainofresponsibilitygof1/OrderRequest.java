package chainofresponsibilitygof1;

import buildergof.Delivery;
import buildergof.PaymentMethod;

import java.util.Map;

public class OrderRequest {
    public String name;
    public String address;
    public String phone;
    public Delivery delivery;
    public PaymentMethod paymentMethod;
    public Map<String, Long> stock;

    public OrderRequest(String name, String address, String phone, Delivery delivery, PaymentMethod paymentMethod, Map<String, Long> stock){
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.delivery = delivery;
        this.paymentMethod = paymentMethod;
        this.stock = stock;
    }
}
