package task1.status;

import task1.Order;

/**
 * Интерфейс для классов, которые будут реализовывать изменение статуса доставки заказа
 */
public interface OrderShippingStatusUpdater {
    /**
     * Метод для изменения статуса доставки у заказа
     * @param order
     */
    void updateShippingStatus(Order order);
}
