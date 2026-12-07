package chainofresponsibilitygof2;

public class PostHandler extends DeliveryHandler{
    @Override
    public void handle(OrderRequest request) {
        if(Delivery.POST != request.delivery){
            super.handle(request);

        }else{
            System.out.println("Post");

        }

    }
}
