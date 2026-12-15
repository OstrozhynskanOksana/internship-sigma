package bridge;

public class Sms implements Channel{
    @Override
    public void send(String notification) {
        System.out.println("Sms - " + notification);

    }
}
