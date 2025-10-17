package bridge;

public class HybridCourseDelivery implements DeliveryMethod {
    @Override
    public void deliver() {
        System.out.println("Delivering course content through hybrid online and offline methods");
    }

    @Override
    public String getDeliveryType() {
        return "Hybrid";
    }

    @Override
    public double getDeliveryCost() {
        return 8.0;
    }
}
