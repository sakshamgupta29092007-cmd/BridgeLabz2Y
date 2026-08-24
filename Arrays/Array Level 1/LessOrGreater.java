import java.util.*;
public class LessOrGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for(int i=0;i<arr.length;i++){
            System.out.print("Enter the Numbers: ");
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                System.out.println("The Given Number is ZERO");
            }
            else if(arr[i]<0){
                System.out.println("The Given Number is Negative");
            }
            else{
                System.out.println("The Given Number is Positive");
                if(arr[i]%2==0){
                    System.out.println("The Given Number is Even");
                }
                else{
                    System.out.println("The Given Number is Odd");
                }
            }
        }
    }
}
