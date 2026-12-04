import java.util.*;
public class StockSpanProblem {
 static int[] span(int[] p){int n=p.length;int[] ans=new int[n];Stack<Integer>s=new Stack<>();for(int i=0;i<n;i++){while(!s.empty()&&p[s.peek()]<=p[i])s.pop();ans[i]=s.empty()?i+1:i-s.peek();s.push(i);}return ans;}
 public static void main(String[] a){Scanner sc=new Scanner(System.in);System.out.print("Number of days: ");int n=sc.nextInt();int[]p=new int[n];System.out.println("Enter prices:");for(int i=0;i<n;i++)p[i]=sc.nextInt();System.out.println("Spans: "+Arrays.toString(span(p)));}
}
