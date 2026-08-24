import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();

        long temp = Math.abs(num);
        int count = temp == 0 ? 1 : 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int[] digits = new int[count];
        int[] frequency = new int[10];

        temp = Math.abs(num);

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int)(temp % 10);
            temp /= 10;
        }

        for (int digit : digits)
            frequency[digit]++;

        for (int i = 0; i < 10; i++)
            if (frequency[i] > 0)
                System.out.println(i + " = " + frequency[i]);
    }
}