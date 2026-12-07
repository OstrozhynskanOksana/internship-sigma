package chainofresponsibilitygof2;

public class Main {
    static void main() {
        DeliveryHandler courier = new CourierHandler();
        DeliveryHandler pickup = new PickupHandler();
        DeliveryHandler post = new PostHandler();

        courier.setNextHandler(pickup);
        pickup.setNextHandler(post);

        Handler chain = courier;

        chain.handle(new OrderRequest(Delivery.COURIER));
        chain.handle(new OrderRequest(Delivery.PICKUP));
        chain.handle(new OrderRequest(Delivery.POST));
        chain.handle(new OrderRequest(null));
    }
}
