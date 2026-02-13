package task1.updater;

import task1.Order;

/**
 * Интерфейс репозитория заказов
 */
public interface OrderRepository {
    /**
     * Сохранить заказ в репозиторий
     * @param order
     */
    void saveOrder(Order order);
}
