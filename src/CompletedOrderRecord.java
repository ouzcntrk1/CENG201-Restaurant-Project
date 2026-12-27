public class CompletedOrderRecord {
    int orderId;
    String customerName;
    long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    @Override
    public String toString() {
        return "CompletedOrder [id=" + orderId + ", customer=" + customerName + ", time=" + completionTime + "]";
    }
}