package adaptergof;

import java.math.BigDecimal;

public class ThirdPartyPaymentAdapter implements PaymentGateway {
    private final ThirdPartyPaymentClient client;

    public ThirdPartyPaymentAdapter(ThirdPartyPaymentClient client) {
        this.client = client;
    }

    @Override
    public BigDecimal pay(BigDecimal amount) {
        double result = client.makePayment(amount.doubleValue());
        return BigDecimal.valueOf(result);
    }

    @Override
    public BigDecimal refund(BigDecimal amount) {
        double result = client.makeRefund(amount.doubleValue());
        return BigDecimal.valueOf(result);
    }

    @Override
    public Status getStatus() {
        String status = client.checkStatus();
        switch (status) {
            case "OK":          return Status.SUCCESSFUL;
            case "IN_PROGRESS": return Status.PENDING;
            default:            return Status.FAILED;
        }
    }
}
