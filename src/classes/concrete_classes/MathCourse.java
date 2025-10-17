package classes.concrete_classes;

import classes.Course;

public class MathCourse implements Course {
    private String courseName = "Mathematics Fundamentals";
    private double basePrice = 99.99;

    @Override
    public void getShortDescriptionAboutCourse() {
        System.out.println("Math Course designed for beginner math olympiad students");
    }

    @Override
    public void deliverContent() {
        System.out.println("Delivering Math Content: Basic arithmetic, algebra, and problem-solving techniques");
    }

    @Override
    public String getCourseName() {
        return courseName;
    }

    @Override
    public double getCoursePrice() {
        return basePrice;
    }
}
