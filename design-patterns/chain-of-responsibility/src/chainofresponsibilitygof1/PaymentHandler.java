package chainofresponsibilitygof1;

public class PaymentHandler extends OrderHandler {
    @Override
    public void handle(OrderRequest request) {
        if(request.paymentMethod == null){
            System.out.println("Payment is invalid");
            return;
        }
        super.handle(request);


    }
}
