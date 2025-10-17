package bridge;

public class BridgeMathCourse extends BridgeCourse {
    private String courseName = "Mathematics Fundamentals";
    private double basePrice = 99.99;

    public BridgeMathCourse(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void getShortDescriptionAboutCourse() {
        System.out.println("Math Course designed for beginner math olympiad students");
    }

    @Override
    public String getCourseName() {
        return courseName;
    }

    @Override
    protected double getBasePrice() {
        return basePrice;
    }
}
