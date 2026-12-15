package bridge;

public class OrderNotification extends Notification{
    private final String number;

    OrderNotification(Channel channel, String number) {
        super(channel);
        this.number =  number;


    }


    @Override
    String buildNotification() {
        return "Order number: " + number;
    }
}
