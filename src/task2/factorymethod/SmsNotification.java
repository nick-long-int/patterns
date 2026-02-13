package task2.factorymethod;

public class SmsNotification implements Notification {
    @Override
    public void send(String text) {
        System.out.println("SMS: " + text);
    }
}
