public class Main {
    public static void main(String[] args) {
        // --- Task 1: Order List ---
        OrderList list = new OrderList();

        // adding 5 orders
        list.addOrder(new Order(101, "Ali Yilmaz", 4, 3, 1005));
        list.addOrder(new Order(102, "Ayse Demir", 2, 2, 1010));
        list.addOrder(new Order(103, "Mehmet Kaya", 7, 5, 1015));
        list.addOrder(new Order(104, "Zeynep Celik", 1, 1, 1020));
        list.addOrder(new Order(105, "Can Ozturk", 5, 4, 1025));

        System.out.println("All orders:");
        list.printList();

        // remove order 103
        System.out.println("\nRemoving order 103...");
        list.removeOrder(103);

        // search order 104
        System.out.println("\nSearching order 104...");
        Order result = list.findOrder(104);
        if (result != null) {
            System.out.println("Found: " + result);
        } else {
            System.out.println("Not found");
        }

        // print final list
        System.out.println("\nFinal list:");
        list.printList();

        // --- Task 2: Food Queue ---
        System.out.println("\n--- Task 2: Food Queue ---");
        FoodQueue queue = new FoodQueue();

        // add 8 food requests
        queue.enqueue(new FoodRequest(101, 2, 1100));
        queue.enqueue(new FoodRequest(102, 1, 1105));
        queue.enqueue(new FoodRequest(103, 4, 1110));
        queue.enqueue(new FoodRequest(104, 3, 1115));
        queue.enqueue(new FoodRequest(105, 2, 1120));
        queue.enqueue(new FoodRequest(106, 5, 1125));
        queue.enqueue(new FoodRequest(107, 1, 1130));
        queue.enqueue(new FoodRequest(108, 3, 1135));

        System.out.println("Queue size before processing: " + queue.size());

        // process 3 requests
        System.out.println("Processing 3 requests...");
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());

        System.out.println("\nRemaining queue (size " + queue.size() + "):");
        queue.printQueue();
    }
}