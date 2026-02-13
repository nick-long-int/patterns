package task1.confirmation;

import task1.Order;

/**
 * Класс для отправки подтверждения заказа по Email
 */
public class EmailConfirmationSender implements ConfirmationSender {
    @Override
    public void sendConfirmation(Order order) {
        System.out.println("Send confirmation to email for order #"+ order.getId());
    }
}
