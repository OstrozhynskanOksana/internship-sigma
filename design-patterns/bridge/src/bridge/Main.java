package bridge;

public class Main {
    static void main() {
    Channel emailChannel = new Email();
    Channel smsChannel = new Sms();

    Notification orderNotification = new OrderNotification(emailChannel, "254");
    Notification promoNotification = new PromoNotification(smsChannel, "MarryChristmas2026");

    orderNotification.setHead("Order: ");
    orderNotification.setMessage("your order is ready");
    orderNotification.sendNotification();

    promoNotification.setHead("Promo code: ");
    promoNotification.setMessage("you have got your promo code!");
    promoNotification.sendNotification();

    }
}
