public class Main {
    static int nextOrderId = 1;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = ConsoleInput.readInt("Enter your choice: ");

            if (choice == 1) addItemToMenu();
            else if (choice == 2) searchItem();
            else if (choice == 3) MenuLinkedList.display();
            else if (choice == 4) createNewOrder();
            else if (choice == 5) prepareNextOrder();
            else if (choice == 6) OrderQueue.display();
            else if (choice == 7) deleteItemFromMenu();
            else if (choice == 8) {
                running = false;
                System.out.println("Thank you for using Restaurant Management System.");
            } else {
                System.out.println("Invalid choice. Please choose from 1 to 8.");
            }
        }

        ConsoleInput.close();
    }

    static void displayMainMenu() {
        System.out.println("\n===== Restaurant Management System ====="
                + "\n1. Add Item to Menu"
                + "\n2. Search Item"
                + "\n3. Show Menu"
                + "\n4. New Order"
                + "\n5. Prepare Next Order"
                + "\n6. Show Pending Orders"
                + "\n7. Delete Item from Menu"
                + "\n8. Exit");
    }

    static void addItemToMenu() {
        int itemId = ConsoleInput.readInt("Enter item ID: ");
        if (itemId <= 0) {
            System.out.println("Item ID must be greater than zero.");
            return;
        }
        if (MenuLinkedList.searchById(itemId) != null) {
            System.out.println("This item ID already exists.");
            return;
        }
        String itemName = ConsoleInput.readNonEmptyText("Enter item name: ");
        double itemPrice = ConsoleInput.readPositivePrice("Enter item price: ");
        MenuLinkedList.insertAtEnd(itemId, itemName, itemPrice);
        System.out.println("Item added to the menu successfully.");
    }

    static void searchItem() {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by name");
        int searchChoice = ConsoleInput.readInt("Choose search type: ");
        MenuLinkedList.Node foundItem = null;

        if (searchChoice == 1) foundItem = MenuLinkedList.searchById(
                ConsoleInput.readInt("Enter item ID: "));
        else if (searchChoice == 2) foundItem = MenuLinkedList.searchByName(
                ConsoleInput.readNonEmptyText("Enter item name: "));
        else {
            System.out.println("Invalid search type.");
            return;
        }
        if (foundItem == null) {
            System.out.println("Item not found.");
        } else {
            System.out.println("ID: " + foundItem.itemId
                    + " | Name: " + foundItem.itemName
                    + " | Price: " + foundItem.itemPrice);
        }
    }

    static void deleteItemFromMenu() {
        if (MenuLinkedList.head == null) {
            System.out.println("Menu is empty. There is no item to delete.");
            return;
        }
        MenuLinkedList.display();
        int itemId = ConsoleInput.readInt("Enter the ID of the item to delete: ");
        if (MenuLinkedList.deleteById(itemId)) {
            System.out.println("Item deleted from the menu successfully.");
        } else {
            System.out.println("Item not found. Nothing was deleted.");
        }
    }

    static void createNewOrder() {
        if (MenuLinkedList.head == null) {
            System.out.println("Cannot create an order because the menu is empty.");
            return;
        }
        if (OrderQueue.isFull()) {
            System.out.println("The order queue is full. Please prepare an order first.");
            return;
        }
        MenuLinkedList.display();
        Order newOrder = new Order(nextOrderId);
        boolean editingOrder = true;
        while (editingOrder) {
            System.out.println("\n1. Add item to order\n2. Remove item from order\n3. Finish order");
            int orderChoice = ConsoleInput.readInt("Choose an order operation: ");
            if (orderChoice == 1) addItemToOrder(newOrder);
            else if (orderChoice == 2) removeItemFromOrder(newOrder);
            else if (orderChoice == 3) editingOrder = false;
            else {
                System.out.println("Invalid choice. Please choose from 1 to 3.");
            }
        }
        if (newOrder.itemCount == Order.MAX_ITEMS) {
            System.out.println("The order has reached its maximum of "
                    + Order.MAX_ITEMS + " items.");
        }
        if (newOrder.itemCount == 0) {
            System.out.println("Order cancelled because no items were selected.");
            return;
        }
        newOrder.displayDetails();
        int confirmation;
        do {
            confirmation = ConsoleInput.readInt("Enter 1 to confirm or 2 to cancel: ");
            if (confirmation != 1 && confirmation != 2) {
                System.out.println("Please enter 1 or 2.");
            }
        } while (confirmation != 1 && confirmation != 2);

        if (confirmation == 2) {
            System.out.println("Order cancelled.");
            return;
        }

        if (OrderQueue.enqueue(newOrder)) {
            nextOrderId++;
            System.out.println("Order added to the queue successfully.");
        } else {
            System.out.println("Could not add the order. The queue may be full.");
        }
    }

    static void addItemToOrder(Order order) {
        if (order.itemCount == Order.MAX_ITEMS) {
            System.out.println("The order is full. Remove an item before adding another.");
            return;
        }
        int itemId = ConsoleInput.readInt("Enter menu item ID: ");
        MenuLinkedList.Node menuItem = MenuLinkedList.searchById(itemId);
        if (menuItem == null) {
            System.out.println("Item not found. Please enter an ID from the menu.");
            return;
        }
        int quantity = ConsoleInput.readPositiveInt("Enter quantity: ");
        if (order.addItem(menuItem, quantity)) {
            System.out.println("Item added to the order.");
        } else {
            System.out.println("Could not add this item to the order.");
        }
    }

    static void removeItemFromOrder(Order order) {
        if (order.itemCount == 0) {
            System.out.println("There are no items to remove.");
            return;
        }
        order.displayDetails();
        int itemId = ConsoleInput.readInt("Enter the menu item ID to remove: ");
        if (order.removeItemById(itemId)) {
            System.out.println("Item removed from the order.");
        } else {
            System.out.println("That item is not in this order.");
        }
    }

    static void prepareNextOrder() {
        Order nextOrder = OrderQueue.dequeue();
        if (nextOrder == null) {
            System.out.println("There are no pending orders to prepare.");
            return;
        }

        System.out.println("Preparing the next order:");
        nextOrder.displayDetails();
        System.out.println("Order prepared successfully.");
    }

}
