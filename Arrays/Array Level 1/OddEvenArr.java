import java.util.*;
public class OddEvenArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        if(num<=0){
            System.out.println("Error");
            return;
        }
        
        int[] odd = new int[num/2+1];
        int[] even = new int[num/2+1];
        int indexodd = 0;
        int indexeven = 0;

        for(int i=1;i<=num;i++){
            if(i%2==0){
                even[indexeven] = i;
                indexeven++;
            }else{
                odd[indexodd] = i;
                indexodd++;
            }
        }
        
        System.out.println("Odd Number:");
        for(int i=0;i<indexodd;i++){
            System.out.println(odd[i]+" ");
        }

        System.out.println("Even Number:");
        for(int i=0;i<indexeven;i++){
            System.out.println(even[i]+" ");
        }
    }
}
