public class MenuLinkedList {
    static class Node {
        int itemId;
        String itemName;
        double itemPrice;
        Node next;

        Node(int id, String name, double price) {
            itemId = id;
            itemName = name;
            itemPrice = price;
            next = null;
        }
    }

    static Node head;

    static void insertAtEnd(int id, String name, double price) {
        Node newNode = new Node(id, name, price);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    static Node searchById(int id) {
        Node current = head;

        while (current != null) {
            if (current.itemId == id) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    static Node searchByName(String name) {
        Node current = head;

        while (current != null) {
            if (current.itemName.equalsIgnoreCase(name)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    static boolean deleteById(int id) {
        if (head == null) {
            return false;
        }

        if (head.itemId == id) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.itemId != id) {
            current = current.next;
        }

        if (current.next == null) {
            return false;
        }

        current.next = current.next.next;
        return true;
    }

    static void display() {
        if (head == null) {
            System.out.println("Menu is empty.");
            return;
        }

        Node current = head;
        System.out.println("----- Menu -----");
        while (current != null) {
            System.out.println("ID: " + current.itemId
                    + " | Name: " + current.itemName
                    + " | Price: " + current.itemPrice);
            current = current.next;
        }
    }
}
