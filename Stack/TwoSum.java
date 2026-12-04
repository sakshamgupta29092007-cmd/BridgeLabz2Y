import java.util.*;
public class TwoSum {
 static int[] twoSum(int[]a,int target){Map<Integer,Integer>m=new HashMap<>();for(int i=0;i<a.length;i++){int need=target-a[i];if(m.containsKey(need))return new int[]{m.get(need),i};m.put(a[i],i);}return new int[0];}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Array size: ");int n=s.nextInt();int[]a=new int[n];System.out.println("Enter elements:");for(int i=0;i<n;i++)a[i]=s.nextInt();System.out.print("Target: ");int t=s.nextInt();int[]r=twoSum(a,t);System.out.println(r.length==0?"No pair found":"Indices: "+Arrays.toString(r));}
}
