import java.util.ArrayList;
import java.util.Scanner;

public class RoundRobinScheduling {
    static class Process {
        int id, burst, remaining, priority, completion;
        Process next;
        Process(int id, int burst, int priority) {
            this.id = id; this.burst = burst; this.remaining = burst; this.priority = priority;
        }
    }
    static Process tail;
    static Scanner sc = new Scanner(System.in);

    static void addProcess() {
        System.out.print("Process ID: "); int id = sc.nextInt();
        System.out.print("Burst time: "); int burst = sc.nextInt();
        System.out.print("Priority: "); int priority = sc.nextInt();
        if (burst <= 0) { System.out.println("Burst time must be positive."); return; }
        Process p = new Process(id, burst, priority);
        if (tail == null) { tail = p; p.next = p; }
        else { p.next = tail.next; tail.next = p; tail = p; }
    }
    static void display() {
        if (tail == null) { System.out.println("No processes."); return; }
        Process t = tail.next;
        do {
            System.out.println("P" + t.id + " | Remaining burst: " + t.remaining + " | Priority: " + t.priority);
            t = t.next;
        } while (t != tail.next);
    }
    static void simulate() {
        if (tail == null) { System.out.println("No processes to schedule."); return; }
        System.out.print("Time quantum: "); int quantum = sc.nextInt();
        if (quantum <= 0) { System.out.println("Time quantum must be positive."); return; }

        ArrayList<Process> processes = new ArrayList<>();
        Process t = tail.next;
        do { processes.add(t); t = t.next; } while (t != tail.next);

        int time = 0, unfinished = processes.size();
        while (unfinished > 0) {
            Process prev = tail, current = tail.next;
            boolean hadWork = false;
            while (current != tail.next || prev == tail) {
                if (current.remaining > 0) {
                    hadWork = true;
                    int run = Math.min(quantum, current.remaining);
                    System.out.println("Process P" + current.id + " runs for " + run + " units.");
                    current.remaining -= run;
                    time += run;
                    if (current.remaining == 0) {
                        current.completion = time;
                        unfinished--;
                        System.out.println("P" + current.id + " completed.");
                    }
                }
                prev = current;
                current = current.next;
                if (current == tail.next) break;
            }
            System.out.println("Queue after round:");
            display();
            if (!hadWork) break;
        }

        double totalWaiting = 0, totalTurnaround = 0;
        System.out.println("\nPID\tBurst\tCompletion\tWaiting\tTurnaround");
        for (Process p : processes) {
            int tat = p.completion;
            int waiting = tat - p.burst;
            totalWaiting += waiting; totalTurnaround += tat;
            System.out.println(p.id + "\t" + p.burst + "\t" + p.completion + "\t\t" + waiting + "\t" + tat);
        }
        System.out.println("Average waiting time: " + totalWaiting / processes.size());
        System.out.println("Average turnaround time: " + totalTurnaround / processes.size());
        tail = null;
    }
    static void remove(int id) {
        if (tail == null) return;
        Process prev = tail, t = tail.next;
        do {
            if (t.id == id) {
                if (t == prev) tail = null;
                else { prev.next = t.next; if (t == tail) tail = prev; }
                return;
            }
            prev = t; t = t.next;
        } while (t != tail.next);
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add process  2 Display queue  3 Run Round Robin  4 Remove by ID  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addProcess(); break;
                case 2: display(); break;
                case 3: simulate(); break;
                case 4: System.out.print("Process ID: "); remove(sc.nextInt()); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
