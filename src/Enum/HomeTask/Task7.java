package Enum.HomeTask;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Eded siyahisini daxil edin: ");
        String siyahi= scanner.nextLine();
        String[]numbers= siyahi.split(",");

        int minValue = Integer.MIN_VALUE;
        int maxValue=Integer.MAX_VALUE;

        for (String number :numbers){
            number=number.trim();
            if (!number.isEmpty()) {
                int num = Integer.valueOf(number);
                if (num < minValue) {
                    minValue = num;
                }
                if (num > maxValue) {
                    maxValue = num;
                }
            }
        }
        System.out.println("En kicik eded"+minValue);
        System.out.println("En boyuk eded "+maxValue);

    }
}
