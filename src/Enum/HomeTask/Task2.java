package Enum.HomeTask;

import java.util.Scanner;

public class Task2 {
public enum Season{
    WINTER(5),
    SPRING(20),
    SUMMER(35),
    AUTUMN(15);
    private final double averageTemperature;

    Season(double averageTemperature) {
        this.averageTemperature = averageTemperature;
    }

    public double getAverageTemperature() {
        return averageTemperature;
    }
    public static Season findSeasonByMonth(int month){
        for (Season season: Season.values()){
            if (month<1 || month>12){
                throw new IllegalArgumentException("Invalid month! Enter a number between 1-12: ");
            }
        }
        return
        switch (month){
            case 12, 1, 2 ->Season.WINTER;
            case 3, 4, 5 ->Season.SPRING;
            case 6, 7, 8 -> Season.SUMMER;
            case 9, 10, 11-> Season.AUTUMN;
            default -> throw new IllegalStateException("Unexpected value: " + month);
        };
    }

    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Enter month (1-12): ");
        int month= scanner.nextInt();
        Season season= Season.findSeasonByMonth(month);
        System.out.println("Season: "+season);
        System.out.println("Average temperature: "+season.averageTemperature+"°C");
    }
}
}
