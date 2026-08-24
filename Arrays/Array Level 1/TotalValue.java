import java.util.*;
public class TotalValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[10];
        double sum = 0.0;
        int index = 0;

        while (true) {
            if(index ==10){
                break;
            }

            System.out.print("Enter a positive number: ");
            double number = sc.nextDouble();

            if(number<=0){
                break;
            }

            arr[index] = number;
            index++;
        }
        System.out.println("Number Entered");

        for(int i=0;i<index;i++){
            System.out.println(arr[i]);
            sum +=arr[i];
        }
        System.out.println("Sum of all Number: "+ sum);
    }
}
