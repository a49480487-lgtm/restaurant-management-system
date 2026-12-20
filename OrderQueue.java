public class OrderQueue {
    static final int MAX_SIZE = 5;
    static Order[] orders = new Order[MAX_SIZE];
    static int front = 0;
    static int rear = -1;

    static boolean isEmpty() {
        return rear == -1;
    }

    static boolean isFull() {
        return rear == MAX_SIZE - 1;
    }

    static boolean enqueue(Order newOrder) {
        if (newOrder == null || newOrder.itemCount == 0 || isFull()) {
            return false;
        }

        rear++;
        orders[rear] = newOrder;
        return true;
    }

    static Order dequeue() {
        if (isEmpty()) {
            return null;
        }

        Order firstOrder = orders[front];

        for (int i = front; i < rear; i++) {
            orders[i] = orders[i + 1];
        }

        orders[rear] = null;
        rear--;
        return firstOrder;
    }

    static void display() {
        if (isEmpty()) {
            System.out.println("There are no pending orders.");
            return;
        }

        System.out.println("----- Pending Orders -----");
        for (int i = front; i <= rear; i++) {
            System.out.println("Pending order " + (i - front + 1) + ":");
            orders[i].displayDetails();
        }
    }
}
