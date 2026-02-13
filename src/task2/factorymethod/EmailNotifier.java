package task2.factorymethod;

public class EmailNotifier extends Notifier {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }

    @Override
    protected void sendNotification(String text) {
        createNotification().send(text);
    }
}
