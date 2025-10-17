package bridge;

public class OnlineCourseDelivery implements DeliveryMethod {
    @Override
    public void deliver() {
        System.out.println("Delivering course content online via video streaming");
    }

    @Override
    public String getDeliveryType() {
        return "Online";
    }

    @Override
    public double getDeliveryCost() {
        return 0.0;
    }
}
