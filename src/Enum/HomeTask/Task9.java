package Enum.HomeTask;

import java.util.Scanner;

public class Task9 {
    public enum Grade {
        A,
        B,
        C,
        D,
        F
    }

    public class GradeCalculator {
        public static Grade getGrade(int score) {
            if (score >= 90) return Grade.A;
            else if (score >= 80) return Grade.B;
            else if (score >= 70) return Grade.C;
            else if (score >= 60) return Grade.D;
            else return Grade.F;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Balınızı daxil edin: ");
        String input = sc.nextLine();

        int score = Integer.parseInt(input);
        Grade grade = GradeCalculator.getGrade(score);

        System.out.println("Qiymetiniz: " + grade);

    }
}
