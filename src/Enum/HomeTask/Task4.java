package Enum.HomeTask;

public class Task4 {
    public enum Currency{
        USD(1.7),
        EUR(1.99),
        AZN(1);


        private final double rateToAZN;

        Currency(double rateToAZN) {
            this.rateToAZN= rateToAZN;
        }
        public double convertToAZN(double amount){
            return amount*rateToAZN;
        }

        public static void main(String[] args) {
            Double result1= Currency.USD.convertToAZN(100);
            Double result2= Currency.EUR.convertToAZN(100);
            System.out.println("100 USD="+result1+"AZN");
            System.out.println("100 EUR="+result2+"AZN");

        }
    }

}
