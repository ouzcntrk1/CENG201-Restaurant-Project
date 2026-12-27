public class FoodRequest {
    int orderId;
    int foodRequestCount;
    long requestTime;

    public FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return "FoodRequest [orderId=" + orderId + ", count=" + foodRequestCount + ", time=" + requestTime + "]";
    }
}
