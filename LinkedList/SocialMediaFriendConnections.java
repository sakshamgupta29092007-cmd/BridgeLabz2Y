import java.util.ArrayList;
import java.util.Scanner;

public class SocialMediaFriendConnections {
    static class User {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        User next;
        User(int id, String name, int age) { this.id = id; this.name = name; this.age = age; }
    }
    static User head;
    static Scanner sc = new Scanner(System.in);

    static User findUser(int id) {
        for (User u = head; u != null; u = u.next) if (u.id == id) return u;
        return null;
    }
    static void addUser() {
        System.out.print("User ID: "); int id = sc.nextInt(); sc.nextLine();
        if (findUser(id) != null) { System.out.println("ID already exists."); return; }
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Age: "); int age = sc.nextInt();
        User u = new User(id, name, age);
        if (head == null) head = u;
        else { User t = head; while (t.next != null) t = t.next; t.next = u; }
        System.out.println("User added.");
    }
    static void addFriend() {
        System.out.print("First user ID: "); int a = sc.nextInt();
        System.out.print("Second user ID: "); int b = sc.nextInt();
        User u = findUser(a), v = findUser(b);
        if (u == null || v == null || a == b) { System.out.println("Invalid user IDs."); return; }
        if (!u.friends.contains(b)) u.friends.add(b);
        if (!v.friends.contains(a)) v.friends.add(a);
        System.out.println("Friend connection added.");
    }
    static void removeFriend() {
        System.out.print("First user ID: "); int a = sc.nextInt();
        System.out.print("Second user ID: "); int b = sc.nextInt();
        User u = findUser(a), v = findUser(b);
        if (u != null) u.friends.remove(Integer.valueOf(b));
        if (v != null) v.friends.remove(Integer.valueOf(a));
        System.out.println("Connection removed if it existed.");
    }
    static void mutualFriends() {
        System.out.print("First user ID: "); int a = sc.nextInt();
        System.out.print("Second user ID: "); int b = sc.nextInt();
        User u = findUser(a), v = findUser(b);
        if (u == null || v == null) { System.out.println("User not found."); return; }
        boolean found = false;
        for (int id : u.friends) if (v.friends.contains(id)) {
            User f = findUser(id);
            if (f != null) System.out.println(f.id + " - " + f.name);
            found = true;
        }
        if (!found) System.out.println("No mutual friends.");
    }
    static void displayFriends() {
        System.out.print("User ID: "); int id = sc.nextInt(); User u = findUser(id);
        if (u == null) { System.out.println("User not found."); return; }
        if (u.friends.isEmpty()) { System.out.println("No friends."); return; }
        for (int friendId : u.friends) {
            User f = findUser(friendId);
            if (f != null) System.out.println(f.id + " - " + f.name);
        }
    }
    static void searchUser() {
        System.out.println("1 By ID  2 By name"); int ch = sc.nextInt(); sc.nextLine();
        boolean found = false;
        if (ch == 1) {
            System.out.print("User ID: "); User u = findUser(sc.nextInt());
            if (u != null) { print(u); found = true; }
        } else if (ch == 2) {
            System.out.print("Name: "); String name = sc.nextLine();
            for (User u = head; u != null; u = u.next)
                if (u.name.equalsIgnoreCase(name)) { print(u); found = true; }
        }
        if (!found) System.out.println("User not found.");
    }
    static void countFriends() {
        for (User u = head; u != null; u = u.next)
            System.out.println(u.name + " (ID " + u.id + "): " + u.friends.size() + " friends");
    }
    static void print(User u) {
        System.out.println("ID: " + u.id + ", Name: " + u.name + ", Age: " + u.age +
                           ", Friends: " + u.friends.size());
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add user  2 Add friend connection  3 Remove connection");
            System.out.println("4 Mutual friends  5 Display friends  6 Search user  7 Count friends  0 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: addUser(); break; case 2: addFriend(); break; case 3: removeFriend(); break;
                case 4: mutualFriends(); break; case 5: displayFriends(); break; case 6: searchUser(); break;
                case 7: countFriends(); break; case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
