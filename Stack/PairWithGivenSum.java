import java.util.*;
public class PairWithGivenSum {
 static boolean hasPair(int[]a,int target){Set<Integer>seen=new HashSet<>();for(int x:a){if(seen.contains(target-x)){System.out.println("Pair: "+(target-x)+" and "+x);return true;}seen.add(x);}return false;}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Array size: ");int n=s.nextInt();int[]a=new int[n];System.out.println("Enter elements:");for(int i=0;i<n;i++)a[i]=s.nextInt();System.out.print("Target: ");int t=s.nextInt();if(!hasPair(a,t))System.out.println("No pair found.");}
}
