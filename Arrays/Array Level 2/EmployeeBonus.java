import java.util.*;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] a = new double[10][2], b = new double[10][2];
        double tb = 0, old = 0, news = 0;

        for (int i = 0; i < 10; i++) {
            double s, y;
            do {
                System.out.print("Salary: ");
                s = sc.nextDouble();
                System.out.print("Years: ");
                y = sc.nextDouble();
                if (s < 0 || y < 0) System.out.println("Invalid");
            } while (s < 0 || y < 0);
            a[i][0] = s;
            a[i][1] = y;
        }

        for (int i = 0; i < 10; i++) {
            double bonus = a[i][0] * (a[i][1] > 5 ? 0.05 : 0.02);
            b[i][0] = bonus;
            b[i][1] = a[i][0] + bonus;
            tb += bonus;
            old += a[i][0];
            news += b[i][1];
        }

        System.out.println("Total Bonus = " + tb);
        System.out.println("Old Salary = " + old);
        System.out.println("New Salary = " + news);
    }
}