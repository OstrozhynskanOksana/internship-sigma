package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

public interface Handler {
boolean handle(OrderRequest request);
}
