package task1.status;

import task1.Order;

/**
 * Класс с реализацией метода по обновлению статуса заказа
 */
public class OrderShippingStatusUpdaterImpl implements OrderShippingStatusUpdater {
    @Override
    public void updateShippingStatus(Order order) {
        order.setShippingStatus("shipped");
        System.out.println("Sipping status updated for order #" + order.getId());
    }
}
