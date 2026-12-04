import java.util.*;
public class SlidingWindowMaximum {
 static int[] maxWindow(int[] a,int k){if(k<=0||k>a.length)return new int[0];int[]r=new int[a.length-k+1];Deque<Integer>d=new ArrayDeque<>();for(int i=0;i<a.length;i++){while(!d.isEmpty()&&d.peekFirst()<=i-k)d.pollFirst();while(!d.isEmpty()&&a[d.peekLast()]<=a[i])d.pollLast();d.offerLast(i);if(i>=k-1)r[i-k+1]=a[d.peekFirst()];}return r;}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Array size: ");int n=s.nextInt();int[]a=new int[n];System.out.println("Enter elements:");for(int i=0;i<n;i++)a[i]=s.nextInt();System.out.print("Window size: ");int k=s.nextInt();int[]r=maxWindow(a,k);System.out.println(r.length==0?"Invalid window size":Arrays.toString(r));}
}
