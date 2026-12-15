package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

public class PaymentHandler implements Handler{
    @Override
    public boolean handle(OrderRequest request) {
        if(request.paymentMethod == null){
           throw new IllegalArgumentException();
        }
        return true;
    }
}
