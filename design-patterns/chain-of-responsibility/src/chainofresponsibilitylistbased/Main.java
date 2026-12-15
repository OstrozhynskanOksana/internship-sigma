package chainofresponsibilitylistbased;

import buildergof.Delivery;
import buildergof.PaymentMethod;
import chainofresponsibilitygof1.OrderRequest;

import java.util.List;
import java.util.Map;

public class Main {
    static void main() {
        HandlerChain chain = new HandlerChain(List.of(
                new PersonalDataHandler(),
                new DeliveryHandler(),
                new StockHandler(),
                new PaymentHandler()));

        chain.process(new OrderRequest("a", "b", "a", Delivery.COURIER, PaymentMethod.CARD, Map.of("d", 1L)));
    }
}
