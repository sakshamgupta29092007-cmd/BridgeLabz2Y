import java.util.*;
public class MeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[11];
        double sum = 0;

        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextDouble();
        }

        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }
        double mean = sum/arr.length;
        System.out.println("The mean height of players is: "+mean);
    }
}
