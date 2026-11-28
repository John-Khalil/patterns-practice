package facade;

public class OrderFacade {

    private PaymentService payment;
    private InventoryService inventory;
    private ShippingService shipping;
    private NotificationService notification;

    public OrderFacade() {
        payment = new PaymentService();
        inventory = new InventoryService();
        shipping = new ShippingService();
        notification = new NotificationService();
    }

    public void placeOrder(String product, double amount) {

        inventory.checkStock(product);

        payment.processPayment(amount);

        shipping.arrangeShipping(product);

        notification.sendConfirmation();
    }
}
