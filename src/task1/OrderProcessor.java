package task1;

import task1.confirmation.ConfirmationSender;
import task1.invoice.InvoiceGenerator;
import task1.status.OrderShippingStatusUpdater;
import task1.updater.OrderRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс для обработки заказов интернет-магазина
 */
public class OrderProcessor {
    private List<Order> orders = new ArrayList<>();

    private final ConfirmationSender sender;
    private final OrderRepository repository;
    private final OrderShippingStatusUpdater statusUpdater;
    private final InvoiceGenerator invoiceGenerator;

    public OrderProcessor(ConfirmationSender confirmationSender,
                          OrderRepository inventoryUpdater,
                          OrderShippingStatusUpdater statusUpdater,
                          InvoiceGenerator invoiceGenerator)
    {
        this.sender = confirmationSender;
        this.repository = inventoryUpdater;
        this.statusUpdater = statusUpdater;
        this.invoiceGenerator = invoiceGenerator;
    }

    /**
     * Метод обработки. Если статус "подтвержден", то отправляется нотификация,
     * заказ сохраняется на склад, генерируется отчет.
     * Если статутс "отправленный", то происходит изменение статуса заказа
     */
    public void processOrders() {
        for (Order order : orders) {
            if (order.getShippingStatus().equals("confirmed")) {
                sender.sendConfirmation(order);
                repository.saveOrder(order);
                invoiceGenerator.generateInvoice(order);
            } else if (order.getShippingStatus().equals("shipped")) {
                statusUpdater.updateShippingStatus(order);
            }
        }
    }
}