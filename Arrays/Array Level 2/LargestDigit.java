import java.util.*;

class LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int[] d = new int[10];
        int i = 0;
        while (n != 0) {
            d[i++] = n % 10;
            n /= 10;
            if (i == 10) break;
        }

        int max = -1, second = -1;
        for (int j = 0; j < i; j++) {
            if (d[j] > max) {
                second = max;
                max = d[j];
            } else if (d[j] > second && d[j] != max)
                second = d[j];
        }

        System.out.println("Largest = " + max);
        System.out.println("Second Largest = " + second);
    }
}