package bridge;

public class BridgeProgrammingCourse extends BridgeCourse {
    private String courseName = "Programming Fundamentals";
    private double basePrice = 149.99;

    public BridgeProgrammingCourse(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void getShortDescriptionAboutCourse() {
        System.out.println("Programming Course designed for beginner programmers");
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
