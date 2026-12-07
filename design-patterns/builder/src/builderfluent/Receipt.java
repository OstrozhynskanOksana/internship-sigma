package builderfluent;

import buildergof.Delivery;
import buildergof.Package;
import buildergof.PaymentMethod;

import java.util.HashMap;
import java.util.Map;

public class Receipt {
    private final Map<String, Long> items;
    private final Delivery delivery;
    private final PaymentMethod payment;
    private final buildergof.Package packaging;


    private Receipt(Builder builder) {
        this.items = builder.items;
        this.delivery = builder.delivery;
        this.payment = builder.payment;
        this.packaging = builder.packaging;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Map<String, Long> items = new HashMap<>();
        private Delivery delivery;
        private PaymentMethod payment;
        private buildergof.Package packaging;


        public Builder items(Map<String, Long> items) {
            this.items.putAll(items);
            return this;
        }

        public Builder delivery(Delivery delivery) {
            this.delivery = delivery;
            return this;
        }

        public Builder payment(PaymentMethod payment) {
            this.payment = payment;
            return this;

        }

        public Builder packaging(Package packaging){
            this.packaging = packaging;
            return this;
        }

        public Receipt build(){
            if(items == null){
                throw new IllegalArgumentException("items must bot be null");
            }
            return new Receipt(this);
        }

    }
}
