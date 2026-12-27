public class Order {
    int orderId;
    String customerName;
    int tableNumber;
    int itemCount;
    long orderTime;

    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    // print order info
    @Override
    public String toString() {
        return "Order [id=" + orderId + ", name=" + customerName +
                ", table=" + tableNumber + ", items=" + itemCount +
                ", time=" + orderTime + "]";
    }
}
