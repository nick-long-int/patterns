package task1.invoice;

import task1.Order;

/**
 * Интерфейс для классов, которые будут реализовывать метод генерации отчетов
 */
public interface InvoiceGenerator {
    /**
     * Метод для генерации отчета
     * @param order
     */
    void generateInvoice(Order order);
}
