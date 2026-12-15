package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

import java.util.List;

public class HandlerChain {
    private final List<Handler> handlers;

    public HandlerChain(List<Handler> handlers) {
        this.handlers = List.copyOf(handlers);
    }

    public void process(OrderRequest request){
        for(Handler handler : handlers){
            handler.handle(request);
        }
    }
}
