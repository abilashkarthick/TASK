import java.util.Scanner;

public class DeliveryDistanceCalculator {
    public static int calculateDeliveryCharge(int distance) {
        int charge = 0;
        for (int d = 1; d <= distance; d++) {
            if (d <= 3) {
                charge += 20;
            } else if (d <= 7) {
                charge += 15;
            } else {
                charge += 10;
            }
        }
        return charge;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int distance = sc.nextInt();
        System.out.println("Delivery Charge: " + calculateDeliveryCharge(distance));
        sc.close();
    }
}
