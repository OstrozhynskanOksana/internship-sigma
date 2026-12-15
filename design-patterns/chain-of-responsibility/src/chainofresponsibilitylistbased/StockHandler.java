package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

public class StockHandler implements Handler {
    @Override
    public boolean handle(OrderRequest request) {
        if(request.stock == null || !isValid(request)){
           throw new IllegalArgumentException();
        }
        return true;


    }

    private boolean isValid(chainofresponsibilitygof1.OrderRequest request) {
        if(request.stock.isEmpty()){
            return false;
        }
        return true;

    }
}
