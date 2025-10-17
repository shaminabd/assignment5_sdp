package decorators;

import classes.Course;

public abstract class CourseDecorator implements Course {
    protected Course decoratedCourse;
    
    public CourseDecorator(Course course) {
        decoratedCourse = course;
    }
    
    @Override
    public void getShortDescriptionAboutCourse() {
        decoratedCourse.getShortDescriptionAboutCourse();
    }
    
    @Override
    public void deliverContent() {
        decoratedCourse.deliverContent();
    }
    
    @Override
    public String getCourseName() {
        return decoratedCourse.getCourseName();
    }
    
    public Course getDecoratedCourse() {
        return decoratedCourse;
    }
}
