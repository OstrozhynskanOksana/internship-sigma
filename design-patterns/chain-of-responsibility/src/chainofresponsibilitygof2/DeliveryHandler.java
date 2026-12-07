package chainofresponsibilitygof2;


public abstract class DeliveryHandler implements Handler {
    private Handler nextHandler;

    public Handler setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    @Override
    public void handle(OrderRequest request) {
        if(nextHandler != null){
            nextHandler.handle(request);
        }else{
            System.out.println("Handling is impossible");
        }

    }
}
