<div align="center">

# restaurant-management-system

**A console restaurant manager in Java: a linked-list menu, an array-backed order queue, validated input.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![No dependencies](https://img.shields.io/badge/dependencies-none-brightgreen?style=flat-square)

```console
$ javac *.java && java Main
```

</div>

---

A console-based restaurant management system written in Java, built as a Data Structures course project.

The program manages the two things a restaurant deals with all day: the menu it offers, and the queue of orders waiting to be prepared.

## What it does

The program runs as a repeating eight-option text menu:

1. Add an item to the menu
2. Search for an item, by ID or by name
3. Show the whole menu
4. Take a new order
5. Prepare the next order
6. Show the pending orders
7. Delete an item from the menu
8. Exit

An order is built item by item, shows its subtotal for each line and its total, and has to be confirmed before it joins the queue.

## Data structures

**The menu is a singly linked list** (`MenuLinkedList`). The number of items on a menu is not known in advance and changes over time. Adding an item costs one new node and one pointer change, and deleting one costs a single pointer change, with no shifting of the elements that follow. Searching is linear, which is fine for a menu-sized list.

**Pending orders are a queue** (`OrderQueue`), built on a fixed array of five slots with front and rear indices. Orders are added at the rear and prepared from the front, so the first order placed is the first order prepared, which is how a kitchen actually works. The bounded capacity keeps memory fixed and makes a full queue an explicit, handled state.

**A single order is a fixed-size array** (`Order`), ten slots of `OrderItem`, each holding the item ID, name, price and quantity and computing its own subtotal. A fixed array suits one order because the number of different items in an order has a natural limit. Copying the name and price into the order when the item is chosen means a later menu price change cannot alter an order that was already taken.

## Input handling

All keyboard input goes through `ConsoleInput`, which re-prompts until it gets a value it can accept: whole numbers only, positive quantities, positive prices that are neither infinite nor undefined, and non-empty text. Business rules are enforced in `Main`: item IDs must be positive and unique, an order cannot be created on an empty menu or a full queue, an order is capped at ten items, an empty order is cancelled, and every order is shown for confirmation before it is queued.

## Files

| File | Responsibility |
| --- | --- |
| `Main.java` | The main menu, the operations behind each choice, and the business rules |
| `MenuLinkedList.java` | The menu, as a singly linked list: insert, search by ID, search by name, delete, display |
| `Order.java` | One customer order, its items, subtotals and total |
| `OrderQueue.java` | The pending orders, as an array-backed queue |
| `ConsoleInput.java` | All keyboard input and its validation |

## How to run

You need a JDK (Java 17 or later).

```
javac *.java
java Main
```
