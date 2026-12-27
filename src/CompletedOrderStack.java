public class CompletedOrderStack {

    class Node {
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top;
    int size;

    public CompletedOrderStack() {
        top = null;
        size = 0;
    }

    // add new record to top of stack
    public void push(CompletedOrderRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // remove and return top record
    public CompletedOrderRecord pop() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }
        CompletedOrderRecord removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

    // look at top record without removing
    public CompletedOrderRecord peek() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }
        return top.data;
    }

    // print all records in stack
    public void printStack() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
