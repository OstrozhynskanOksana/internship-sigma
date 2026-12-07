package chainofresponsibilitygof2;

public class PickupHandler extends DeliveryHandler{
    @Override
    public void handle(OrderRequest request) {
        if (Delivery.PICKUP != request.delivery) {
            super.handle(request);

        } else {
            System.out.println("Pickup");

        }
    }
}
