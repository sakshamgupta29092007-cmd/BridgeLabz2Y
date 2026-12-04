import java.util.Scanner;

public class MovieManagementSystem {
    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;
        Node(String title, String director, int year, double rating) {
            this.title = title; this.director = director; this.year = year; this.rating = rating;
        }
    }
    static Node head, tail;
    static Scanner sc = new Scanner(System.in);

    static Node readMovie() {
        sc.nextLine();
        System.out.print("Movie title: "); String title = sc.nextLine();
        System.out.print("Director: "); String director = sc.nextLine();
        System.out.print("Release year: "); int year = sc.nextInt();
        System.out.print("Rating: "); double rating = sc.nextDouble();
        return new Node(title, director, year, rating);
    }
    static void addBeginning() {
        Node n = readMovie();
        if (head == null) head = tail = n;
        else { n.next = head; head.prev = n; head = n; }
    }
    static void addEnd() {
        Node n = readMovie();
        if (tail == null) head = tail = n;
        else { tail.next = n; n.prev = tail; tail = n; }
    }
    static void addAtPosition() {
        System.out.print("Position (1-based): "); int pos = sc.nextInt();
        if (pos < 1) { System.out.println("Invalid position."); return; }
        if (pos == 1) { addBeginning(); return; }
        Node t = head;
        for (int i = 1; t != null && i < pos - 1; i++) t = t.next;
        if (t == null) { System.out.println("Invalid position."); return; }
        if (t == tail) { addEnd(); return; }
        Node n = readMovie();
        n.next = t.next; n.prev = t; t.next.prev = n; t.next = n;
    }
    static void remove() {
        sc.nextLine(); System.out.print("Title to remove: "); String title = sc.nextLine();
        Node t = head;
        while (t != null && !t.title.equalsIgnoreCase(title)) t = t.next;
        if (t == null) { System.out.println("Movie not found."); return; }
        if (t.prev != null) t.prev.next = t.next; else head = t.next;
        if (t.next != null) t.next.prev = t.prev; else tail = t.prev;
        System.out.println("Movie removed.");
    }
    static void search() {
        System.out.println("1 Search by director  2 Search by rating");
        int ch = sc.nextInt(); sc.nextLine();
        String director = "";
        double rating = 0;
        if (ch == 1) { System.out.print("Director: "); director = sc.nextLine(); }
        else if (ch == 2) { System.out.print("Rating: "); rating = sc.nextDouble(); }
        else return;
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if ((ch == 1 && t.director.equalsIgnoreCase(director)) ||
                (ch == 2 && Double.compare(t.rating, rating) == 0)) { print(t); found = true; }
        }
        if (!found) System.out.println("No matching movie found.");
    }
    static void updateRating() {
        sc.nextLine(); System.out.print("Movie title: "); String title = sc.nextLine();
        for (Node t = head; t != null; t = t.next) if (t.title.equalsIgnoreCase(title)) {
            System.out.print("New rating: "); t.rating = sc.nextDouble();
            System.out.println("Rating updated."); return;
        }
        System.out.println("Movie not found.");
    }
    static void print(Node n) {
        System.out.println(n.title + " | " + n.director + " | " + n.year + " | Rating: " + n.rating);
    }
    static void displayForward() {
        if (head == null) { System.out.println("No movies."); return; }
        for (Node t = head; t != null; t = t.next) print(t);
    }
    static void displayReverse() {
        if (tail == null) { System.out.println("No movies."); return; }
        for (Node t = tail; t != null; t = t.prev) print(t);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add beginning  2 Add end  3 Add at position  4 Remove title");
            System.out.println("5 Search director/rating  6 Update rating  7 Forward  8 Reverse  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addBeginning(); break; case 2: addEnd(); break; case 3: addAtPosition(); break;
                case 4: remove(); break; case 5: search(); break; case 6: updateRating(); break;
                case 7: displayForward(); break; case 8: displayReverse(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
