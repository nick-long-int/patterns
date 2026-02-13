package task2.factorymethod;

public class EmailNotification implements Notification {
    @Override
    public void send(String text) {
        System.out.println("Email: " + text);
    }
}
