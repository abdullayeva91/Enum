package Enum.HomeTask;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Uc eded daxil edin");
        String str1= scanner.nextLine();
        String str2 = scanner.nextLine();
        String str3= scanner.nextLine();
        int num1= Integer.parseInt(str1);
        int num2= Integer.parseInt(str2);
        int num3= Integer.parseInt(str3);

        int sum=num1+num2+num3;
        System.out.println("Ededlerin cemi"+sum);
    }
}
