import java.util.Scanner;

public class TicketReservationSystem {
    static class Node {
        int ticketId; String customer, movie, seat, bookingTime; Node next;
        Node(int ticketId, String customer, String movie, String seat, String bookingTime) {
            this.ticketId = ticketId; this.customer = customer; this.movie = movie;
            this.seat = seat; this.bookingTime = bookingTime;
        }
    }
    static Node tail;
    static Scanner sc = new Scanner(System.in);

    static void bookTicket() {
        System.out.print("Ticket ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Customer name: "); String customer = sc.nextLine();
        System.out.print("Movie name: "); String movie = sc.nextLine();
        System.out.print("Seat number: "); String seat = sc.nextLine();
        System.out.print("Booking time: "); String time = sc.nextLine();
        Node n = new Node(id, customer, movie, seat, time);
        if (tail == null) { tail = n; n.next = n; }
        else { n.next = tail.next; tail.next = n; tail = n; }
        System.out.println("Ticket booked.");
    }
    static void removeTicket() {
        if (tail == null) { System.out.println("No bookings."); return; }
        System.out.print("Ticket ID: "); int id = sc.nextInt();
        Node prev = tail, t = tail.next;
        do {
            if (t.ticketId == id) {
                if (t == prev) tail = null;
                else { prev.next = t.next; if (t == tail) tail = prev; }
                System.out.println("Ticket cancelled."); return;
            }
            prev = t; t = t.next;
        } while (t != tail.next);
        System.out.println("Ticket not found.");
    }
    static void display() {
        if (tail == null) { System.out.println("No booked tickets."); return; }
        Node t = tail.next;
        do {
            System.out.println("Ticket " + t.ticketId + " | " + t.customer + " | " + t.movie +
                    " | Seat: " + t.seat + " | " + t.bookingTime);
            t = t.next;
        } while (t != tail.next);
    }
    static void search() {
        if (tail == null) { System.out.println("No bookings."); return; }
        System.out.println("1 By customer  2 By movie"); int ch = sc.nextInt(); sc.nextLine();
        System.out.print(ch == 1 ? "Customer name: " : "Movie name: "); String key = sc.nextLine();
        boolean found = false; Node t = tail.next;
        do {
            if ((ch == 1 && t.customer.equalsIgnoreCase(key)) ||
                (ch == 2 && t.movie.equalsIgnoreCase(key))) {
                System.out.println("Ticket " + t.ticketId + " | " + t.customer + " | " + t.movie +
                        " | Seat: " + t.seat + " | " + t.bookingTime);
                found = true;
            }
            t = t.next;
        } while (t != tail.next);
        if (!found) System.out.println("No matching ticket.");
    }
    static void count() {
        int c = 0;
        if (tail != null) { Node t = tail.next; do { c++; t = t.next; } while (t != tail.next); }
        System.out.println("Total booked tickets: " + c);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Book ticket  2 Cancel by ticket ID  3 Display tickets");
            System.out.println("4 Search customer/movie  5 Count tickets  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: bookTicket(); break; case 2: removeTicket(); break; case 3: display(); break;
                case 4: search(); break; case 5: count(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
