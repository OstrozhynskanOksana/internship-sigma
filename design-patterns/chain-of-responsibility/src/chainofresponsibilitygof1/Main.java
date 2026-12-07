package chainofresponsibilitygof1;

import buildergof.Delivery;
import buildergof.PaymentMethod;

import java.util.Map;

public class Main {
    static void main() {
        OrderHandler data = new PersonalDataHandler();
        OrderHandler payment = new PaymentHandler();
        OrderHandler stock = new StockHandler();
        OrderHandler delivery = new DeliveryHandler();

        data.setNextHandler(stock);
        stock.setNextHandler(delivery);
        delivery.setNextHandler(payment);

        OrderRequest request = new OrderRequest(
                "Oksana", "address", "phone", Delivery.COURIER, PaymentMethod.CARD, Map.of("phone", 2L));
        OrderRequest request1 = new OrderRequest(
                "Oksana", null, "phone", Delivery.COURIER, PaymentMethod.CARD, Map.of("phone", 2L));
        OrderRequest request2 = new OrderRequest(
                "Oksana", "address", "phone", null, PaymentMethod.CARD, Map.of("phone", 2L));
        OrderRequest request3 = new OrderRequest(
                "Oksana", "address", "phone", Delivery.COURIER, PaymentMethod.CARD, Map.of());

        Handler chain = data;
        data.handle(request);
        data.handle(request1);
        data.handle(request2);
        data.handle(request3);
    }
}
