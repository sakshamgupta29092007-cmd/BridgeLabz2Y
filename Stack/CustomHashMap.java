import java.util.*;
public class CustomHashMap {
 static class MyHashMap {
  static class Node {int key,value;Node next;Node(int k,int v){key=k;value=v;}}
  Node[] buckets=new Node[10];
  int hash(int key){return Math.floorMod(key,buckets.length);}
  void put(int k,int v){int i=hash(k);for(Node n=buckets[i];n!=null;n=n.next)if(n.key==k){n.value=v;return;}Node n=new Node(k,v);n.next=buckets[i];buckets[i]=n;}
  Integer get(int k){for(Node n=buckets[hash(k)];n!=null;n=n.next)if(n.key==k)return n.value;return null;}
  void remove(int k){int i=hash(k);Node n=buckets[i],prev=null;while(n!=null){if(n.key==k){if(prev==null)buckets[i]=n.next;else prev.next=n.next;System.out.println("Removed.");return;}prev=n;n=n.next;}System.out.println("Key not found.");}
  void display(){for(int i=0;i<buckets.length;i++){System.out.print(i+": ");for(Node n=buckets[i];n!=null;n=n.next)System.out.print("("+n.key+","+n.value+")->");System.out.println("null");}}
 }
 public static void main(String[]x){Scanner s=new Scanner(System.in);MyHashMap m=new MyHashMap();while(true){System.out.println("\\n1 Put 2 Get 3 Delete 4 Display 0 Exit");int c=s.nextInt();if(c==1){System.out.print("Key value: ");m.put(s.nextInt(),s.nextInt());}else if(c==2){System.out.print("Key: ");Integer v=m.get(s.nextInt());System.out.println(v==null?"Not found":"Value: "+v);}else if(c==3){System.out.print("Key: ");m.remove(s.nextInt());}else if(c==4)m.display();else if(c==0)return;else System.out.println("Invalid choice.");}}
}
