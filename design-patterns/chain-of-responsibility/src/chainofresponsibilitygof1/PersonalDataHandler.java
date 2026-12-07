package chainofresponsibilitygof1;

public class PersonalDataHandler extends OrderHandler{
    @Override
    public void handle(OrderRequest request) {
    if(!isValid(request)){
        System.out.println("Personal data is invalid");
        return;
    }
    super.handle(request);

    }

    private boolean isValid(OrderRequest request){
        if(request.name == null
                || request.address == null
                || request.phone == null
                ){
            return false;
        }
        return true;
    }
}
