import java.util.*;
public class AllZeroSumSubarrays {
 static void printAll(int[]a){Map<Long,List<Integer>>m=new HashMap<>();m.put(0L,new ArrayList<>(Arrays.asList(-1)));long sum=0;boolean found=false;for(int i=0;i<a.length;i++){sum+=a[i];if(m.containsKey(sum))for(int prev:m.get(sum)){System.out.println("Subarray indices "+(prev+1)+" to "+i);found=true;}m.computeIfAbsent(sum,k->new ArrayList<>()).add(i);}if(!found)System.out.println("No zero-sum subarray.");}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Array size: ");int n=s.nextInt();int[]a=new int[n];System.out.println("Enter elements:");for(int i=0;i<n;i++)a[i]=s.nextInt();printAll(a);}
}
