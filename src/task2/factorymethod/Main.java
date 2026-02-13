package task2.factorymethod;

public class Main {
    public static void main(String[] args) {
        Notifier notifier = switch (args.length > 0 ? args[0] : "email"){
            case "sms" -> new SmsNotifier();
            case "push" -> new PushNotifier();
            default -> new EmailNotifier();
        };

        notifier.sendNotification("Hello, world!");
    }
}
