package chainofresponsibilitylistbased;

import chainofresponsibilitygof1.OrderRequest;

public class PersonalDataHandler implements Handler{
    @Override
    public boolean handle(OrderRequest request) {
        if(!isValid(request)){
           throw new IllegalArgumentException();
        }
        return true;

    }

    private boolean isValid(chainofresponsibilitygof1.OrderRequest request){
        if(request.name == null
                || request.address == null
                || request.phone == null
        ){
            return false;
        }
        return true;

    }
}
