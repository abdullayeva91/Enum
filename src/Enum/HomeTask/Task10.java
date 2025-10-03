package Enum.HomeTask;

import java.util.Scanner;

public class Task10 {
    public enum AccountType {
        SAVINGS(100),
        CHECKING(50),
        BUSINESS(500);

        private final double minBalance;

        AccountType(double minBalance) {
            this.minBalance = minBalance;
        }

        public double getMinBalance() {
            return minBalance;
        }
    }

        public static void main(String[] args) {
            Scanner scanner= new Scanner(System.in);
            System.out.println("Hesab novunu daxil edin: (SAVINGS, CHECKING, BUSINESS)");
            String input =scanner.nextLine().toUpperCase();
            AccountType accountType=AccountType.valueOf(input);
            System.out.println("Balans daxil edin: ");
            String balance= scanner.nextLine();
            double balans=Double.parseDouble(balance);
            if (balans>=accountType.getMinBalance()){
                System.out.println("Balansda kifayet geder pul var");
            }
            else {
                System.out.println("Balansda kifayet geder pul yoxdu: Minimum teleb"+accountType.getMinBalance());
            }
        }

}
