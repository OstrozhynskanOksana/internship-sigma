package bridge;

public class Email implements Channel{
    @Override
    public void send(String notification) {
        System.out.println("Email - " + notification);

    }
}
