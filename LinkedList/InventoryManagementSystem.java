import java.util.Scanner;

public class InventoryManagementSystem {
    static class Node {
        String name; int id, quantity; double price; Node next;
        Node(String name, int id, int quantity, double price) {
            this.name = name; this.id = id; this.quantity = quantity; this.price = price;
        }
    }
    static Node head;
    static Scanner sc = new Scanner(System.in);

    static Node readItem() {
        sc.nextLine(); System.out.print("Item name: "); String name = sc.nextLine();
        System.out.print("Item ID: "); int id = sc.nextInt();
        System.out.print("Quantity: "); int q = sc.nextInt();
        System.out.print("Price: "); double p = sc.nextDouble();
        return new Node(name, id, q, p);
    }
    static void addBeginning() { Node n = readItem(); n.next = head; head = n; }
    static void addEnd() {
        Node n = readItem();
        if (head == null) { head = n; return; }
        Node t = head; while (t.next != null) t = t.next; t.next = n;
    }
    static void addAtPosition() {
        System.out.print("Position (1-based): "); int pos = sc.nextInt();
        if (pos < 1) { System.out.println("Invalid position."); return; }
        if (pos == 1) { addBeginning(); return; }
        Node t = head; for (int i = 1; t != null && i < pos - 1; i++) t = t.next;
        if (t == null) { System.out.println("Invalid position."); return; }
        Node n = readItem(); n.next = t.next; t.next = n;
    }
    static Node findById(int id) {
        for (Node t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }
    static void remove() {
        System.out.print("Item ID: "); int id = sc.nextInt();
        if (head != null && head.id == id) { head = head.next; System.out.println("Removed."); return; }
        Node t = head;
        while (t != null && t.next != null && t.next.id != id) t = t.next;
        if (t == null || t.next == null) System.out.println("Item not found.");
        else { t.next = t.next.next; System.out.println("Removed."); }
    }
    static void updateQuantity() {
        System.out.print("Item ID: "); int id = sc.nextInt(); Node n = findById(id);
        if (n == null) System.out.println("Item not found.");
        else { System.out.print("New quantity: "); n.quantity = sc.nextInt(); System.out.println("Updated."); }
    }
    static void search() {
        System.out.println("1 By ID  2 By name"); int ch = sc.nextInt(); sc.nextLine();
        boolean found = false;
        if (ch == 1) {
            System.out.print("ID: "); int id = sc.nextInt(); Node n = findById(id);
            if (n != null) { print(n); found = true; }
        } else if (ch == 2) {
            System.out.print("Name: "); String name = sc.nextLine();
            for (Node t = head; t != null; t = t.next)
                if (t.name.equalsIgnoreCase(name)) { print(t); found = true; }
        }
        if (!found) System.out.println("Item not found.");
    }
    static void totalValue() {
        double total = 0;
        for (Node t = head; t != null; t = t.next) total += t.price * t.quantity;
        System.out.println("Total inventory value: " + total);
    }
    static void sort() {
        System.out.println("Sort by: 1 Name  2 Price"); int field = sc.nextInt();
        System.out.println("Order: 1 Ascending  2 Descending"); int order = sc.nextInt();
        if ((field != 1 && field != 2) || (order != 1 && order != 2)) return;
        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                int cmp = field == 1 ? i.name.compareToIgnoreCase(j.name) : Double.compare(i.price, j.price);
                if ((order == 1 && cmp > 0) || (order == 2 && cmp < 0)) {
                    String name = i.name; i.name = j.name; j.name = name;
                    int id = i.id; i.id = j.id; j.id = id;
                    int q = i.quantity; i.quantity = j.quantity; j.quantity = q;
                    double p = i.price; i.price = j.price; j.price = p;
                }
            }
        }
        System.out.println("Inventory sorted.");
    }
    static void print(Node n) {
        System.out.println(n.id + " | " + n.name + " | Qty: " + n.quantity + " | Price: " + n.price);
    }
    static void display() {
        if (head == null) { System.out.println("Inventory is empty."); return; }
        for (Node t = head; t != null; t = t.next) print(t);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add beginning  2 Add end  3 Add position  4 Remove ID");
            System.out.println("5 Update quantity  6 Search  7 Total value  8 Sort  9 Display  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addBeginning(); break; case 2: addEnd(); break; case 3: addAtPosition(); break;
                case 4: remove(); break; case 5: updateQuantity(); break; case 6: search(); break;
                case 7: totalValue(); break; case 8: sort(); break; case 9: display(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
