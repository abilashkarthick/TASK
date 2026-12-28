import java.util.Scanner;

public class ParkingFeeCalculator {
    public static int calculateParkingFee(int hours) {
        int fee = 0;
        for (int h = 1; h <= hours; h++) {
            if (h <= 2) {
                fee += 20;
            } else if (h <= 5) {
                fee += 15;
            } else {
                fee += 10;
            }
        }
        return fee;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours = sc.nextInt();
        System.out.println("Parking Fee: " + calculateParkingFee(hours));
        sc.close();
    }
}
