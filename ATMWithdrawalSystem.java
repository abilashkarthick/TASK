import java.util.Scanner;

public class ATMWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long balance = sc.nextLong();
        long withdraw = sc.nextLong();

        if (withdraw <= 0 || withdraw % 100 != 0) {
            System.out.println("Invalid Withdrawal Amount");
        } else if (withdraw > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= withdraw;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
        sc.close();
    }
}
