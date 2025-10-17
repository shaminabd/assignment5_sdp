package abstract_factory;

import classes.Course;
import bridge.DeliveryMethod;
import bridge.BridgeMathCourse;
import bridge.BridgeProgrammingCourse;

public class StandardCourseFactory extends CourseFactory {
    @Override
    public Course createMathCourse(DeliveryMethod deliveryMethod) {
        return new BridgeMathCourse(deliveryMethod);
    }

    @Override
    public Course createProgrammingCourse(DeliveryMethod deliveryMethod) {
        return new BridgeProgrammingCourse(deliveryMethod);
    }
}
