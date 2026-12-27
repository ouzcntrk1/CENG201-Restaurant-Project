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

        // --- Task 3: Completed Order Stack ---
        System.out.println("\n--- Task 3: Completed Order Stack ---");
        CompletedOrderStack stack = new CompletedOrderStack();

        // add 5 completed order records
        stack.push(new CompletedOrderRecord(101, "Ali Yilmaz", 1200));
        stack.push(new CompletedOrderRecord(102, "Ayse Demir", 1205));
        stack.push(new CompletedOrderRecord(103, "Mehmet Kaya", 1210));
        stack.push(new CompletedOrderRecord(104, "Zeynep Celik", 1215));
        stack.push(new CompletedOrderRecord(105, "Can Ozturk", 1220));

        System.out.println("Most recent record (peek): " + stack.peek());

        // pop 2 records
        System.out.println("Popping 2 records...");
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        System.out.println("\nRemaining stack:");
        stack.printStack();

        // --- Task 4: Integrated Restaurant System ---
        System.out.println("\n--- Task 4: Integrated Restaurant System ---");
        RestaurantSystem system = new RestaurantSystem();

        // add 10 orders (times are mixed so we can see sorting clearly)
        system.addOrder(new Order(201, "Emre Sahin", 3, 2, 1340));
        system.addOrder(new Order(202, "Selin Arslan", 1, 4, 1310));
        system.addOrder(new Order(203, "Burak Yildiz", 6, 1, 1355));
        system.addOrder(new Order(204, "Deniz Aydin", 2, 3, 1305));
        system.addOrder(new Order(205, "Ece Koc", 8, 2, 1325));
        system.addOrder(new Order(206, "Mert Demir", 4, 5, 1350));
        system.addOrder(new Order(207, "Elif Kaya", 5, 2, 1315));
        system.addOrder(new Order(208, "Kaan Celik", 9, 3, 1330));
        system.addOrder(new Order(209, "Buse Ozturk", 7, 1, 1320));
        system.addOrder(new Order(210, "Ozan Kurt", 10, 4, 1345));

        // add 5 food requests
        system.addFoodRequest(new FoodRequest(201, 2, 1342));
        system.addFoodRequest(new FoodRequest(202, 4, 1312));
        system.addFoodRequest(new FoodRequest(203, 1, 1357));
        system.addFoodRequest(new FoodRequest(204, 3, 1307));
        system.addFoodRequest(new FoodRequest(205, 2, 1327));

        // add 2 completed order records manually
        system.addCompletedOrder(new CompletedOrderRecord(199, "Ahmet Can", 1250));
        system.addCompletedOrder(new CompletedOrderRecord(200, "Merve Ak", 1255));

        // process 4 food requests
        System.out.println("Processing 4 food requests...");
        system.processFoodRequest();
        system.processFoodRequest();
        system.processFoodRequest();
        system.processFoodRequest();

        // print final system state
        system.printSystemState();

        // sort remaining active orders by waiting time
        system.sortOrdersByWaitingTime();
    }
}