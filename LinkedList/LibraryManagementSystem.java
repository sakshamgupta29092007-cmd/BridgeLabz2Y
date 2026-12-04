import java.util.Scanner;

public class LibraryManagementSystem {
    static class Node {
        String title, author, genre; int id; boolean available;
        Node prev, next;
        Node(String title, String author, String genre, int id, boolean available) {
            this.title = title; this.author = author; this.genre = genre; this.id = id; this.available = available;
        }
    }
    static Node head, tail;
    static Scanner sc = new Scanner(System.in);

    static Node readBook() {
        sc.nextLine(); System.out.print("Book title: "); String title = sc.nextLine();
        System.out.print("Author: "); String author = sc.nextLine();
        System.out.print("Genre: "); String genre = sc.nextLine();
        System.out.print("Book ID: "); int id = sc.nextInt();
        System.out.print("Available? (true/false): "); boolean available = sc.nextBoolean();
        return new Node(title, author, genre, id, available);
    }
    static void addBeginning() {
        Node n = readBook();
        if (head == null) head = tail = n;
        else { n.next = head; head.prev = n; head = n; }
    }
    static void addEnd() {
        Node n = readBook();
        if (tail == null) head = tail = n;
        else { tail.next = n; n.prev = tail; tail = n; }
    }
    static void addAtPosition() {
        System.out.print("Position (1-based): "); int pos = sc.nextInt();
        if (pos < 1) { System.out.println("Invalid position."); return; }
        if (pos == 1) { addBeginning(); return; }
        Node t = head; for (int i = 1; t != null && i < pos - 1; i++) t = t.next;
        if (t == null) { System.out.println("Invalid position."); return; }
        if (t == tail) { addEnd(); return; }
        Node n = readBook(); n.next = t.next; n.prev = t; t.next.prev = n; t.next = n;
    }
    static void remove() {
        System.out.print("Book ID: "); int id = sc.nextInt(); Node t = head;
        while (t != null && t.id != id) t = t.next;
        if (t == null) { System.out.println("Book not found."); return; }
        if (t.prev != null) t.prev.next = t.next; else head = t.next;
        if (t.next != null) t.next.prev = t.prev; else tail = t.prev;
        System.out.println("Book removed.");
    }
    static void search() {
        System.out.println("1 By title  2 By author"); int ch = sc.nextInt(); sc.nextLine();
        System.out.print(ch == 1 ? "Title: " : "Author: "); String key = sc.nextLine();
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if ((ch == 1 && t.title.equalsIgnoreCase(key)) || (ch == 2 && t.author.equalsIgnoreCase(key))) {
                print(t); found = true;
            }
        }
        if (!found) System.out.println("No matching book.");
    }
    static void updateAvailability() {
        System.out.print("Book ID: "); int id = sc.nextInt();
        for (Node t = head; t != null; t = t.next) if (t.id == id) {
            System.out.print("Available? (true/false): "); t.available = sc.nextBoolean();
            System.out.println("Status updated."); return;
        }
        System.out.println("Book not found.");
    }
    static void print(Node n) {
        System.out.println(n.id + " | " + n.title + " | " + n.author + " | " + n.genre +
                           " | " + (n.available ? "Available" : "Issued"));
    }
    static void forward() {
        if (head == null) { System.out.println("Library is empty."); return; }
        for (Node t = head; t != null; t = t.next) print(t);
    }
    static void reverse() {
        if (tail == null) { System.out.println("Library is empty."); return; }
        for (Node t = tail; t != null; t = t.prev) print(t);
    }
    static void count() {
        int c = 0; for (Node t = head; t != null; t = t.next) c++;
        System.out.println("Total books: " + c);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add beginning  2 Add end  3 Add position  4 Remove ID");
            System.out.println("5 Search  6 Update availability  7 Forward  8 Reverse  9 Count  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addBeginning(); break; case 2: addEnd(); break; case 3: addAtPosition(); break;
                case 4: remove(); break; case 5: search(); break; case 6: updateAvailability(); break;
                case 7: forward(); break; case 8: reverse(); break; case 9: count(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
