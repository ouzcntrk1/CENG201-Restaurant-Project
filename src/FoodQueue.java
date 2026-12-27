public class FoodQueue {

    class Node {
        FoodRequest data;
        Node next;

        Node(FoodRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    Node front;
    Node rear;
    int count;

    public FoodQueue() {
        front = null;
        rear = null;
        count = 0;
    }

    // adds request to the back of queue
    public void enqueue(FoodRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // removes and returns the first request
    public FoodRequest dequeue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return null;
        }

        FoodRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    // returns number of requests
    public int size() {
        return count;
    }

    // prints all requests in queue
    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
