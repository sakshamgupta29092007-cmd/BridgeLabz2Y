import java.util.Scanner;

public class StudentRecordManagement {
    static class Node {
        int roll, age;
        String name, grade;
        Node next;
        Node(int roll, String name, int age, String grade) {
            this.roll = roll; this.name = name; this.age = age; this.grade = grade;
        }
    }

    static Node head;
    static Scanner sc = new Scanner(System.in);

    static void addBeginning() {
        Node n = readStudent();
        n.next = head; head = n;
    }

    static void addEnd() {
        Node n = readStudent();
        if (head == null) { head = n; return; }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    static void addAtPosition() {
        System.out.print("Position (1-based): ");
        int pos = sc.nextInt();
        if (pos < 1) { System.out.println("Invalid position."); return; }
        if (pos == 1) { addBeginning(); return; }
        Node t = head;
        for (int i = 1; t != null && i < pos - 1; i++) t = t.next;
        if (t == null) { System.out.println("Invalid position."); return; }
        Node n = readStudent(); n.next = t.next; t.next = n;
    }

    static Node readStudent() {
        System.out.print("Roll number: "); int roll = sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Age: "); int age = sc.nextInt(); sc.nextLine();
        System.out.print("Grade: "); String grade = sc.nextLine();
        return new Node(roll, name, age, grade);
    }

    static void delete() {
        System.out.print("Roll number to delete: "); int roll = sc.nextInt();
        if (head == null) { System.out.println("List is empty."); return; }
        if (head.roll == roll) { head = head.next; System.out.println("Deleted."); return; }
        Node t = head;
        while (t.next != null && t.next.roll != roll) t = t.next;
        if (t.next == null) System.out.println("Student not found.");
        else { t.next = t.next.next; System.out.println("Deleted."); }
    }

    static Node search(int roll) {
        Node t = head;
        while (t != null) { if (t.roll == roll) return t; t = t.next; }
        return null;
    }

    static void search() {
        System.out.print("Roll number: "); int roll = sc.nextInt();
        Node n = search(roll);
        if (n == null) System.out.println("Student not found.");
        else print(n);
    }

    static void updateGrade() {
        System.out.print("Roll number: "); int roll = sc.nextInt(); sc.nextLine();
        Node n = search(roll);
        if (n == null) System.out.println("Student not found.");
        else { System.out.print("New grade: "); n.grade = sc.nextLine(); System.out.println("Grade updated."); }
    }

    static void print(Node n) {
        System.out.println("Roll: " + n.roll + ", Name: " + n.name + ", Age: " + n.age + ", Grade: " + n.grade);
    }

    static void display() {
        if (head == null) { System.out.println("List is empty."); return; }
        for (Node t = head; t != null; t = t.next) print(t);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add beginning  2 Add end  3 Add at position  4 Delete by roll");
            System.out.println("5 Search by roll  6 Update grade  7 Display  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: delete(); break;
                case 5: search(); break;
                case 6: updateGrade(); break;
                case 7: display(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
