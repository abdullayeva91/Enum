package Enum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>(Arrays.asList( "10", "salam", "25", "java", "50"));
        System.out.println("Orijinal stringlist"+stringList);
        List<Integer>integerList= new ArrayList<>();
        for (String element: stringList){
            try {
                int eded= Integer.parseInt(element);
                integerList.add(eded);
            }catch (NumberFormatException e){


            }
        }
        System.out.println("Eded olan elementler"+integerList);
        int cem =0;
        for (Integer eded: integerList){
            cem+=eded;
        }
        System.out.println("Butun ededlerin cemi"+cem);
    }

}
