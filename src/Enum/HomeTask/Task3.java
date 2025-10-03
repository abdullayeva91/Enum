package Enum.HomeTask;

import Enum.Task3.Order;
import Enum.Task3.OrderStatus;

public class Task3 {
    public enum OrderStatus{
        NEW("Yeni sifaris yaradildi"),
        PROCESSING("Sifaris emal olunur"),
        SHIPPED("Sifaris yoldadir"),
        DELIVERED("Sifaris catdirilib"),
        CANCELLED("Sifaris legv olunub");
        public String message;

        OrderStatus(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public static void main(String[] args) {
            for (OrderStatus status: OrderStatus.values()){
                System.out.println(status+"->"+status.getMessage());
            }
        }
    }
}
