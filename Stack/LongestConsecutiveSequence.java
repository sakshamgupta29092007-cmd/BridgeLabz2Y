import java.util.*;
public class LongestConsecutiveSequence {
 static int longest(int[]a){Set<Integer>set=new HashSet<>();for(int x:a)set.add(x);int best=0;for(int x:set){if(x==Integer.MIN_VALUE||!set.contains(x-1)){int cur=x,len=1;while(cur!=Integer.MAX_VALUE&&set.contains(cur+1)){cur++;len++;}best=Math.max(best,len);}}return best;}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Array size: ");int n=s.nextInt();int[]a=new int[n];System.out.println("Enter elements:");for(int i=0;i<n;i++)a[i]=s.nextInt();System.out.println("Longest consecutive length: "+longest(a));}
}
