package Enum.Task3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(101L, 149.99, OrderStatus.DELIVERED));
        orders.add(new Order(102L, 45.50, OrderStatus.DELIVERED));
        orders.add(new Order(103L, null, OrderStatus.CANCELED));
        orders.add(new Order(104L,89.90,OrderStatus.PROCESSING));
        orders.add(new Order(105L,21.00,OrderStatus.SHIPPED));
        System.out.println("Bütün sifarişlər: ");
        for (Order order: orders) {
            String statusAdi = order.getStatus().getDisplayName();
            System.out.println("Id" + order.getOrderId() + "Status" + statusAdi);
        }
             double totalAmount=0.0;
             for (Order order1: orders){
                 if (order1.getStatus()==OrderStatus.DELIVERED){
                     if (order1.getOrderAmount()!=null){
                         totalAmount+=order1.getOrderAmount();
                         System.out.println("Hesablanmış məbləğ");
                         System.out.println("Çatdırılmış sifarişlərin ümumi məbləği: "+totalAmount);
                     }
                 }
             }



    }
}
