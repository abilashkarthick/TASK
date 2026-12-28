import java.util.Scanner;

public class ArmstrongMeterAnalyzer {
    public static boolean isArmstrong(int number) {
        int original = number;
        int digits = String.valueOf(number).length();
        long sum = 0;

        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }
        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is Not an Armstrong Number");
        }
        sc.close();
    }
}
