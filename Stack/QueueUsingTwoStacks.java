import java.util.*;
public class QueueUsingTwoStacks {
 static Deque<Integer> in=new ArrayDeque<>(), out=new ArrayDeque<>();
 static void transfer(){ if(out.isEmpty()) while(!in.isEmpty()) out.push(in.pop()); }
 static void enqueue(int x){ in.push(x); }
 static Integer dequeue(){ transfer(); return out.isEmpty()?null:out.pop(); }
 static Integer peek(){ transfer(); return out.peek(); }
 public static void main(String[] a){ Scanner s=new Scanner(System.in); while(true){
 System.out.println("\\n1 Enqueue 2 Dequeue 3 Front 4 Display 0 Exit"); int c=s.nextInt();
 if(c==1){System.out.print("Value: "); enqueue(s.nextInt());}
 else if(c==2){Integer x=dequeue(); System.out.println(x==null?"Queue empty":"Removed: "+x);}
 else if(c==3){Integer x=peek(); System.out.println(x==null?"Queue empty":"Front: "+x);}
 else if(c==4){Deque<Integer> q=new ArrayDeque<>(); for(Iterator<Integer> i=out.descendingIterator();i.hasNext();)q.add(i.next()); for(Iterator<Integer> i=in.iterator();i.hasNext();)q.add(i.next()); System.out.println(q);}
 else if(c==0)return; else System.out.println("Invalid choice.");
 }}
}
