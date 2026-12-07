package builderfluent;

import buildergof.Delivery;
import buildergof.Package;
import buildergof.PaymentMethod;

import java.util.Map;

public class Main {
    static void main() {
    Order.builder()
            .items(Map.of("laptop", 1L))
            .payment(PaymentMethod.CARD)
            .packaging(Package.GIFT)
            .build();

    Receipt.builder()
            .items(Map.of("phone", 1L))
            .delivery(Delivery.POST)
            .payment(PaymentMethod.CASH)
            .packaging(Package.STANDARD)
            .build();

    }
}
