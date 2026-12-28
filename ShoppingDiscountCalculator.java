import java.util.Scanner;

public class ShoppingDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        boolean isPremium = sc.nextBoolean();

        int discountPercent;
        if (amount < 1000) {
            discountPercent = 0;
        } else if (amount < 5000) {
            discountPercent = 10;
        } else if (amount < 10000) {
            discountPercent = 20;
        } else {
            discountPercent = 30;
        }

        double afterDiscount = amount - (amount * discountPercent / 100.0);
        int premiumDiscountPercent = isPremium ? 5 : 0;
        double finalAmount = afterDiscount - (afterDiscount * premiumDiscountPercent / 100.0);

        System.out.println("Purchase Amount: " + (long) amount);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Premium Discount: " + premiumDiscountPercent + "%");
        System.out.println("Final Amount: " + Math.round(finalAmount));
        sc.close();
    }
}
