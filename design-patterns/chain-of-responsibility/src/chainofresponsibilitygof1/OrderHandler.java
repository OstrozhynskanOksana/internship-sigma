package chainofresponsibilitygof1;

public abstract class OrderHandler implements Handler {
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
            System.out.println("Handling is over");
        }

    }
}
