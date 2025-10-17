package bridge;

public class OfflineCourseDelivery implements DeliveryMethod {
    @Override
    public void deliver() {
        System.out.println("Delivering course content offline via physical materials");
    }

    @Override
    public String getDeliveryType() {
        return "Offline";
    }

    @Override
    public double getDeliveryCost() {
        return 15.0;
    }
}
