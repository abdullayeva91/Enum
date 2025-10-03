package Enum.Task3;

public class Order{
    private final Long orderId;
    private final Double orderAmount;
    private final OrderStatus status;

    public Order(Long orderId, Double orderAmount, OrderStatus status) {
        this.orderId = orderId;
        this.orderAmount = orderAmount;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Double getOrderAmount() {
        return orderAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
