package task2.factorymethod;

public abstract class Notifier {
    protected abstract Notification createNotification();
    protected abstract void sendNotification(String text);
}
