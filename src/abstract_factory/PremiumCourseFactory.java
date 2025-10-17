package abstract_factory;

import classes.Course;
import bridge.DeliveryMethod;
import bridge.BridgeMathCourse;
import bridge.BridgeProgrammingCourse;
import decorators.CertificateDecorator;
import decorators.GamificationDecorator;
import decorators.MentorSupportDecorator;

public class PremiumCourseFactory extends CourseFactory {
    @Override
    public Course createMathCourse(DeliveryMethod deliveryMethod) {
        Course baseCourse = new BridgeMathCourse(deliveryMethod);
        return new CertificateDecorator(new MentorSupportDecorator(baseCourse));
    }

    @Override
    public Course createProgrammingCourse(DeliveryMethod deliveryMethod) {
        Course baseCourse = new BridgeProgrammingCourse(deliveryMethod);
        return new GamificationDecorator(new CertificateDecorator(baseCourse));
    }
}
