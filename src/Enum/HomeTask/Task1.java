package Enum.HomeTask;

public class Task1 {
    public enum Day{
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY

    }

    public static boolean isWeekend(Day day){
        if (day==Day.SATURDAY||day==Day.SUNDAY){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String[] args) {

      boolean isWeekend = isWeekend(Day.SATURDAY);
        System.out.println("Heftesonudurmu? "+isWeekend);

    }
}
