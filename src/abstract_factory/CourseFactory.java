package abstract_factory;

import classes.Course;
import bridge.DeliveryMethod;

public abstract class CourseFactory {
    public abstract Course createMathCourse(DeliveryMethod deliveryMethod);
    public abstract Course createProgrammingCourse(DeliveryMethod deliveryMethod);
}
