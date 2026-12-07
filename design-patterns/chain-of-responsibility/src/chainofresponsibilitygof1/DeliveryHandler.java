package chainofresponsibilitygof1;

public class DeliveryHandler extends OrderHandler{
    @Override
    public void handle(OrderRequest request) {
    if(request.delivery == null){
        System.out.println("Delivery is invalid");
        return;
    }
        super.handle(request);

    }
}
