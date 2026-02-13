package task2.factorymethod;

public class SmsNotifier extends Notifier {
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }

    @Override
    protected void sendNotification(String text) {
        createNotification().send(text);
    }
}
