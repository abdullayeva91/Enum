package Enum.HomeTask;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Birinci deyeri daxil edin: ");
        String input1= scanner.nextLine();
        System.out.println("Ikinci deyeri daxil edin:");
        String input2= scanner.nextLine();
        boolean value1= Boolean.parseBoolean(input1);
        boolean value2= Boolean.parseBoolean(input2);
        System.out.println("Birinci deyer: "+value1);
        System.out.println("ikinci deyer: "+value2);
    }
}
