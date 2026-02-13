package task1.confirmation;

import task1.Order;

/**
 * Интерфейс для классов, которые отправляют подтверждение
 */
public interface ConfirmationSender {

    /**
     * Метод для отправки нотификации о заказе
     * @param order - заказ
     */
    void sendConfirmation(Order order);
}
