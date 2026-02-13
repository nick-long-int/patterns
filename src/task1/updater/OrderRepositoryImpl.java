package task1.updater;

import task1.Order;

import java.util.HashMap;
import java.util.Map;

/**
 * Реализация репозитория с HashMap, доступ по id заказа
 */
public class OrderRepositoryImpl implements OrderRepository {

    private final Map<Long, Order> inventory = new HashMap<>();

    @Override
    public void saveOrder(Order order) {
        System.out.println(String.format("Save order #%d to inventory", order.getId()));
        inventory.put(Long.valueOf(order.getId()), order);
    }
}
