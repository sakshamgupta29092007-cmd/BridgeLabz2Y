import java.util.*;
public class SortStackUsingRecursion {
 static void insert(Stack<Integer> s,int x){ if(s.isEmpty()||s.peek()<=x){s.push(x);return;} int t=s.pop();insert(s,x);s.push(t); }
 static void sort(Stack<Integer> s){if(s.isEmpty())return;int x=s.pop();sort(s);insert(s,x);}
 public static void main(String[] a){Scanner sc=new Scanner(System.in);Stack<Integer>s=new Stack<>();System.out.print("Number of elements: ");int n=sc.nextInt();System.out.println("Enter elements:");for(int i=0;i<n;i++)s.push(sc.nextInt());sort(s);System.out.println("Sorted stack (bottom to top): "+s);}
}
