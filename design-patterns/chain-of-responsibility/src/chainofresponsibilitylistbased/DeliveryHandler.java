package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

public class DeliveryHandler implements Handler{
    @Override
    public boolean handle(OrderRequest request) {
        if(request.delivery == null){
            throw new IllegalArgumentException();
        }
        return true;
    }
}
