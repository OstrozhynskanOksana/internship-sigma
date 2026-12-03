package adaptergof;



public class ThirdPartyPaymentClient {

    private String lastStatus = "NONE";

    public double makePayment(double amount) {
        lastStatus = "OK";
        return amount;
    }

    public double makeRefund(double amount) {
        lastStatus = "IN_PROGRESS";
        return amount;
    }

    public String checkStatus() {
        return lastStatus;
    }


}
