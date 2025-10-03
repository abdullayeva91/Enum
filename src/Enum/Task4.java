package Enum;

public class Task4 {
    public enum ProductType {
        FOOD(0.1),
        ELECTRONICS(0.18),
        CLOTHES(0.15);

        private final double taxRate;

        ProductType(double taxRate) {
            this.taxRate = taxRate;
        }

        public double calculatePriceWithTax(String basePriceStr) {
            try {
                double basePrice = Double.parseDouble(basePriceStr);
                double taxMultiplier = 1.0 + this.taxRate;
                double finalPrice = basePrice * taxMultiplier;
                return Math.round(finalPrice * 100.0) / 100.0;

            } catch (NumberFormatException e) {
                System.out.println("Xəta: Daxil edilən qiymət ('" + basePriceStr + "') düzgün ədəd formatında deyil.");
                return -1.0;
            }
        }

        public static void main(String[] args) {
            String price1 = "1000";
            String price2 = "10.10";
            double electronicsPrice = ProductType.ELECTRONICS.calculatePriceWithTax(price1);
            System.out.println("Elektronika (" + price1 + " baza qiymət): " + electronicsPrice);

            double foodPrice = ProductType.FOOD.calculatePriceWithTax(price2);
            System.out.println("Qida (" + price2 + " baza qiymət): " + foodPrice);


        }
    }
}