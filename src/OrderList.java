public class OrderList {

    class Node {
        Order data;
        Node next;

        Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;
    Node tail;
    int size;

    public OrderList() {
        head = null;
        tail = null;
        size = 0;
    }

    // adds new order to the end of list
    public void addOrder(Order o) {
        Node newNode = new Node(o);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // deletes order by id
    public boolean removeOrder(int id) {
        if (head == null) {
            return false;
        }

        // if the first node is the one we want to delete
        if (head.data.orderId == id) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }

        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data.orderId == id) {
                // update tail if we delete the last node
                if (temp.next == tail) {
                    tail = temp;
                }
                temp.next = temp.next.next;
                size--;
                return true;
            }
            temp = temp.next;
        }

        return false;
    }

    // search order by id
    public Order findOrder(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.orderId == id) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    // prints all orders
    public void printList() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
