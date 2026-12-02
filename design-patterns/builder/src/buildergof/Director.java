package buildergof;

import java.util.Map;

public class Director {
    public void makeDeliveryOrder(Builder builder, Map<String, Long> items) {
        builder.reset();
        addAllItems(builder, items);
        builder.setDelivery(Delivery.COURIER);
        builder.setPaymentMethod(PaymentMethod.CARD);
        builder.setPackage(Package.STANDARD);
    }

    public void makePickupOrder(Builder builder, Map<String, Long> items) {
        builder.reset();
        addAllItems(builder, items);
        builder.setDelivery(Delivery.PICKUP);
        builder.setPaymentMethod(PaymentMethod.CASH);
        builder.setPackage(Package.STANDARD);
    }

    public void makeCardPaymentOrder(Builder builder, Map<String, Long> items) {
        builder.reset();
        addAllItems(builder, items);
        builder.setDelivery(Delivery.POST);
        builder.setPaymentMethod(PaymentMethod.CARD);
        builder.setPackage(Package.STANDARD);
    }

    public void makeGiftOrder(Builder builder, Map<String, Long> items) {
        builder.reset();
        addAllItems(builder, items);
        builder.setDelivery(Delivery.COURIER);
        builder.setPaymentMethod(PaymentMethod.CARD);
        builder.setPackage(Package.GIFT);
    }

    private void addAllItems(Builder builder, Map<String, Long> items){
        for(Map.Entry<String, Long> entry : items.entrySet()){
            builder.setItems(entry.getKey(), entry.getValue());
        }
    }

}
