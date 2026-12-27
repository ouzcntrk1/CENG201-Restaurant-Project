public class RestaurantSystem {
    OrderList activeOrders;
    FoodQueue foodQueue;
    CompletedOrderStack completedOrders;

    public RestaurantSystem() {
        activeOrders = new OrderList();
        foodQueue = new FoodQueue();
        completedOrders = new CompletedOrderStack();
    }

    // add new order to active list
    public void addOrder(Order order) {
        activeOrders.addOrder(order);
    }

    // add food request to queue
    public void addFoodRequest(FoodRequest request) {
        foodQueue.enqueue(request);
    }

    // add completed order record to stack
    public void addCompletedOrder(CompletedOrderRecord record) {
        completedOrders.push(record);
    }

    // process next food request in queue
    public void processFoodRequest() {
        FoodRequest req = foodQueue.dequeue();
        if (req == null) {
            return;
        }

        System.out.println("Processing request for order ID: " + req.orderId);

        // find order in active list, move it to completed stack
        Order found = activeOrders.findOrder(req.orderId);
        if (found != null) {
            CompletedOrderRecord rec = new CompletedOrderRecord(found.orderId, found.customerName, req.requestTime + 10);
            completedOrders.push(rec);
            activeOrders.removeOrder(found.orderId);
        }
    }

    // print current state of all structures
    public void printSystemState() {
        System.out.println("\n--- Active Orders (Linked List) ---");
        activeOrders.printList();

        System.out.println("\n--- Waiting Food Requests (Queue) ---");
        foodQueue.printQueue();

        System.out.println("\n--- Completed Orders (Stack) ---");
        completedOrders.printStack();
    }

    // sort remaining active orders by orderTime using Insertion Sort
    public void sortOrdersByWaitingTime() {
        if (activeOrders.size == 0) {
            System.out.println("No active orders to sort.");
            return;
        }

        // copy orders from linked list to array
        Order[] arr = new Order[activeOrders.size];
        OrderList.Node temp = activeOrders.head;
        int idx = 0;
        while (temp != null) {
            arr[idx] = temp.data;
            temp = temp.next;
            idx++;
        }

        // insertion sort by orderTime (smaller time = waited longer)
        for (int i = 1; i < arr.length; i++) {
            Order key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].orderTime > key.orderTime) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.println("\n--- Remaining Orders Sorted by Waiting Time ---");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
