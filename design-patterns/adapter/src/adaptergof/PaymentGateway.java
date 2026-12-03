package adaptergof;

import java.math.BigDecimal;

public interface PaymentGateway {
    BigDecimal pay(BigDecimal amount);
    BigDecimal refund(BigDecimal amount);
    Status getStatus();
}
