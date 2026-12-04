import java.util.Scanner;

public class TaskSchedulerCircularList {
    static class Node {
        int id, priority;
        String name, dueDate;
        Node next;
        Node(int id, String name, int priority, String dueDate) {
            this.id = id; this.name = name; this.priority = priority; this.dueDate = dueDate;
        }
    }
    static Node tail, current;
    static Scanner sc = new Scanner(System.in);

    static Node readTask() {
        System.out.print("Task ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Task name: "); String name = sc.nextLine();
        System.out.print("Priority: "); int p = sc.nextInt(); sc.nextLine();
        System.out.print("Due date: "); String date = sc.nextLine();
        return new Node(id, name, p, date);
    }
    static void addBeginning() {
        Node n = readTask();
        if (tail == null) { tail = n; n.next = n; }
        else { n.next = tail.next; tail.next = n; }
        if (current == null) current = n;
    }
    static void addEnd() {
        Node n = readTask();
        if (tail == null) { tail = n; n.next = n; }
        else { n.next = tail.next; tail.next = n; tail = n; }
        if (current == null) current = n;
    }
    static void addAtPosition() {
        System.out.print("Position (1-based): "); int pos = sc.nextInt();
        if (pos < 1) { System.out.println("Invalid position."); return; }
        if (pos == 1) { addBeginning(); return; }
        if (tail == null) { System.out.println("Invalid position."); return; }
        Node t = tail.next;
        for (int i = 1; i < pos - 1 && t != tail; i++) t = t.next;
        if (pos > count() + 1) { System.out.println("Invalid position."); return; }
        Node n = readTask(); n.next = t.next; t.next = n;
        if (t == tail) tail = n;
    }
    static int count() {
        if (tail == null) return 0;
        int c = 0; Node t = tail.next;
        do { c++; t = t.next; } while (t != tail.next);
        return c;
    }
    static void remove() {
        if (tail == null) { System.out.println("No tasks."); return; }
        System.out.print("Task ID to remove: "); int id = sc.nextInt();
        Node prev = tail, t = tail.next;
        do {
            if (t.id == id) {
                if (t == prev) tail = null;
                else { prev.next = t.next; if (t == tail) tail = prev; }
                if (current == t) current = (tail == null) ? null : t.next;
                System.out.println("Task removed."); return;
            }
            prev = t; t = t.next;
        } while (t != tail.next);
        System.out.println("Task not found.");
    }
    static void viewCurrentAndNext() {
        if (current == null) { System.out.println("No tasks."); return; }
        print(current); current = current.next;
        System.out.println("Moved to next task.");
    }
    static void searchPriority() {
        if (tail == null) { System.out.println("No tasks."); return; }
        System.out.print("Priority: "); int p = sc.nextInt();
        boolean found = false; Node t = tail.next;
        do { if (t.priority == p) { print(t); found = true; } t = t.next; } while (t != tail.next);
        if (!found) System.out.println("No task with that priority.");
    }
    static void display() {
        if (tail == null) { System.out.println("No tasks."); return; }
        Node t = tail.next;
        do { print(t); t = t.next; } while (t != tail.next);
    }
    static void print(Node n) {
        System.out.println(n.id + " | " + n.name + " | Priority: " + n.priority + " | Due: " + n.dueDate);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add beginning  2 Add end  3 Add position  4 Remove ID");
            System.out.println("5 Current and next  6 Display  7 Search priority  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addBeginning(); break; case 2: addEnd(); break; case 3: addAtPosition(); break;
                case 4: remove(); break; case 5: viewCurrentAndNext(); break; case 6: display(); break;
                case 7: searchPriority(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
