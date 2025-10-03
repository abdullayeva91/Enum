package Enum;

public class TrafficLight {
    public enum TrafficLightt {
        RED,
        YELLOW,
        GREEN,
    }

    public static void main(String[] args) {
        TrafficLightt trafficLightt= TrafficLightt.YELLOW;
        System.out.println(trafficLightt);
        switch (trafficLightt){
            case RED -> {
                System.out.println("Dayan!");
            }
            case YELLOW -> {
                System.out.println("Hazirlas! ");
            }
            case GREEN -> {
                System.out.println("Hereket et! ");
            }
        }
    }
}
