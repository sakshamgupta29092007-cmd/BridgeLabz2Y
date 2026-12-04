import java.util.Scanner;

public class TextEditorUndoRedo {
    static class Node {
        String text; Node prev, next;
        Node(String text) { this.text = text; }
    }
    static Node head, tail, current;
    static int size = 0;
    static final int LIMIT = 10;
    static Scanner sc = new Scanner(System.in);

    static void addState(String text) {
        if (current != null) {
            Node remove = current.next;
            while (remove != null) { Node next = remove.next; remove.prev = remove.next = null; remove = next; }
            current.next = null; tail = current;
            size = 0; for (Node t = head; t != null; t = t.next) size++;
        }
        Node n = new Node(text);
        if (tail == null) head = tail = current = n;
        else { tail.next = n; n.prev = tail; tail = current = n; }
        size++;
        while (size > LIMIT) { head = head.next; head.prev = null; size--; }
    }
    static void undo() {
        if (current == null || current.prev == null) System.out.println("Nothing to undo.");
        else { current = current.prev; show(); }
    }
    static void redo() {
        if (current == null || current.next == null) System.out.println("Nothing to redo.");
        else { current = current.next; show(); }
    }
    static void show() {
        System.out.println("Current text: " + (current == null ? "" : current.text));
    }
    static void showHistory() {
        for (Node t = head; t != null; t = t.next)
            System.out.println((t == current ? "-> " : "   ") + t.text);
    }
    public static void main(String[] args) {
        addState("");
        while (true) {
            System.out.println("\n1 Enter new text/state  2 Undo  3 Redo  4 Show current  5 Show history  0 Exit");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1: System.out.print("Enter complete text: "); addState(sc.nextLine()); break;
                case 2: undo(); break; case 3: redo(); break; case 4: show(); break;
                case 5: showHistory(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
