import java.util.*;

class DynamicDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int max = 10, i = 0;
        int[] d = new int[max];

        while (n != 0) {
            d[i++] = n % 10;
            n /= 10;

            if (i == max) {
                max += 10;
                int[] temp = new int[max];
                for (int j = 0; j < d.length; j++)
                    temp[j] = d[j];
                d = temp;
            }
        }

        int large = -1, second = -1;
        for (int j = 0; j < i; j++) {
            if (d[j] > large) {
                second = large;
                large = d[j];
            } else if (d[j] > second && d[j] != large)
                second = d[j];
        }

        System.out.println("Largest = " + large);
        System.out.println("Second Largest = " + second);
    }
}