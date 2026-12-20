public class Order {
    static final int MAX_ITEMS = 10;

    static class OrderItem {
        int itemId;
        String itemName;
        double itemPrice;
        int quantity;

        OrderItem(int id, String name, double price, int itemQuantity) {
            itemId = id;
            itemName = name;
            itemPrice = price;
            quantity = itemQuantity;
        }

        double getSubtotal() {
            return itemPrice * quantity;
        }
    }

    int orderId;
    OrderItem[] items = new OrderItem[MAX_ITEMS];
    int itemCount = 0;

    Order(int id) {
        orderId = id;
    }

    boolean addItem(MenuLinkedList.Node menuItem, int quantity) {
        if (menuItem == null || quantity <= 0 || itemCount == MAX_ITEMS) {
            return false;
        }

        items[itemCount] = new OrderItem(
                menuItem.itemId,
                menuItem.itemName,
                menuItem.itemPrice,
                quantity);
        itemCount++;
        return true;
    }

    boolean removeItemById(int itemId) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].itemId == itemId) {
                for (int j = i; j < itemCount - 1; j++) {
                    items[j] = items[j + 1];
                }

                itemCount--;
                items[itemCount] = null;
                return true;
            }
        }
        return false;
    }

    double getTotalPrice() {
        double total = 0;

        for (int i = 0; i < itemCount; i++) {
            total += items[i].getSubtotal();
        }
        return total;
    }
 
    void displayDetails() {
        System.out.println("Order ID: " + orderId);

        if (itemCount == 0) {
            System.out.println("This order has no items.");
            System.out.println("Total: 0.00");
            return;
        }

        for (int i = 0; i < itemCount; i++) {
            OrderItem item = items[i];
            System.out.printf("%s | Quantity: %d | Subtotal: %.2f%n",
                    item.itemName, item.quantity, item.getSubtotal());
        }

        System.out.printf("Total: %.2f%n", getTotalPrice());
    }
}
