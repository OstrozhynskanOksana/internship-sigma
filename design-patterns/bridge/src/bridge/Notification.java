package bridge;

public abstract class Notification {
    protected Channel channel;

    private String notification;

    abstract String buildNotification();

    Notification(Channel channel){
        this.channel = channel;
    }


    public void setHead(String head){
        notification = head + ": ";
    }

    public void setMessage(String message){
        notification += message + ". ";
    }

    public String getNotification(){
        return notification;
    }

    public void setNotification(String value){
        notification += value;
    }

    public void sendNotification(){
        String value = buildNotification();
        channel.send(notification + " " + value);
    }
}
