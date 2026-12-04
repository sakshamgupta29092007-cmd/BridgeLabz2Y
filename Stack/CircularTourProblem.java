import java.util.*;
public class CircularTourProblem {
 static int startPump(int[]p,int[]d){int total=0,current=0,start=0;for(int i=0;i<p.length;i++){int diff=p[i]-d[i];total+=diff;current+=diff;if(current<0){start=i+1;current=0;}}return total>=0&&start<p.length?start:-1;}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Number of pumps: ");int n=s.nextInt();int[]p=new int[n],d=new int[n];for(int i=0;i<n;i++){System.out.print("Petrol at pump "+(i+1)+": ");p[i]=s.nextInt();System.out.print("Distance to next pump: ");d[i]=s.nextInt();}int ans=startPump(p,d);System.out.println(ans<0?"Tour not possible":"Start from pump "+(ans+1));}
}
