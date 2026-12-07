package chainofresponsibilitygof2;

public class CourierHandler extends DeliveryHandler{
    @Override
    public void handle(OrderRequest request) {
        if (Delivery.COURIER != request.delivery) {
            super.handle(request);

        } else {
            System.out.println("Courier");

        }
    }
}
