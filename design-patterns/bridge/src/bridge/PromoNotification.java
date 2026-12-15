package bridge;

public class PromoNotification extends Notification{
    private final String promoCode;

    PromoNotification(Channel channel, String promoCode) {
        super(channel);
        this.promoCode = promoCode;
    }

    @Override
    String buildNotification() {
        return "Promo code: " + promoCode;
    }
}
