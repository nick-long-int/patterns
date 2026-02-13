package task2.factorymethod;

public class PushNotifier extends Notifier {
    @Override
    protected Notification createNotification() {
        return new PushNotification();
    }

    @Override
    protected void sendNotification(String text) {
        createNotification().send(text);
    }
}
