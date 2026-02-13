package task1;

public class Order {
    private int id;
    private String shippingStatus;

    public Order(int id, String status) {
        this.id = id;
        this.shippingStatus = status;
    }

    public int getId() {
        return id;
    }

    public String getShippingStatus() {
        return shippingStatus;
    }

    public void setShippingStatus(String shippingStatus) {
        this.shippingStatus = shippingStatus;
    }
}
