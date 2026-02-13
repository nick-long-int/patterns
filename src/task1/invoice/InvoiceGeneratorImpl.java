package task1.invoice;

import task1.Order;

/**
 * Класс с конкретной реализацией генерации отчета
 */
public class InvoiceGeneratorImpl implements InvoiceGenerator {
    @Override
    public void generateInvoice(Order order) {
        System.out.println("Generating invoice for order #" + order.getId());
    }
}
