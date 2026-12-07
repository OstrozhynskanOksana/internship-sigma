package chainofresponsibilitygof1;


public class StockHandler extends OrderHandler{
    @Override
    public void handle(OrderRequest request) {
        if(request.stock == null || !isValid(request)){
            System.out.println("Out of stock");
            return;
        }
        super.handle(request);


    }

    private boolean isValid(OrderRequest request) {
        if(request.stock.isEmpty()){
            return false;
        }
        return true;
    }
}
