package bridge;

public interface DeliveryMethod {
    void deliver();
    String getDeliveryType();
    double getDeliveryCost();
}
