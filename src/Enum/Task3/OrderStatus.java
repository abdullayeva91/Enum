package Enum.Task3;

public enum OrderStatus {
    PENDING("Gözləmədə"),
    PROCESSING("Icra edilir"),
    SHIPPED("Göndərilib"),
    DELIVERED("Çatdırılıb"),
    CANCELED("Ləğv edilib"),
    ;

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
