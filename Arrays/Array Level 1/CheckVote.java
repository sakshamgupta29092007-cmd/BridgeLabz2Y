import java.util.*;
public class CheckVote {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        for(int i=0;i<arr.length;i++){
            System.out.print("Enter the age of the "+(i+1)+" Student: ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Checking Voting Eligibility");
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=18){
                System.out.println("The Student of the "+arr[i]+" can vote");                
            }
            else{
            System.out.println("The Student of the "+arr[i]+" can't vote"); 
            }
        }
    }
}