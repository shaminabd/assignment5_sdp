package bridge;

import classes.Course;

public abstract class BridgeCourse implements Course {
    protected DeliveryMethod deliveryMethod;
    
    public BridgeCourse(DeliveryMethod deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }
    
    @Override
    public void deliverContent() {
        System.out.println("Course: " + getCourseName());
        deliveryMethod.deliver();
        System.out.println("Course delivery type: " + deliveryMethod.getDeliveryType());
        System.out.println("Course delivery cost: $" + String.format("%.2f", deliveryMethod.getDeliveryCost()));
    }
    
    @Override
    public double getCoursePrice() {
        return getBasePrice() + deliveryMethod.getDeliveryCost();
    }
    
    protected abstract double getBasePrice();
}
