

import java.util.Scanner;

public class WalletTransactionAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long totalDeposits = 0;
        long totalWithdrawals = 0;

        for (int i = 0; i < n; i++) {
            long tx = sc.nextLong();
            if (tx >= 0) {
                totalDeposits += tx;
            } else {
                totalWithdrawals += Math.abs(tx);
            }
        }

        long netAmount = totalDeposits - totalWithdrawals;
        System.out.println("Total Deposits: " + totalDeposits);
        System.out.println("Total Withdrawals: " + totalWithdrawals);
        System.out.println("Net Amount: " + netAmount);
        sc.close();
    }
}
Displaying HospitalPatientManagement.java.