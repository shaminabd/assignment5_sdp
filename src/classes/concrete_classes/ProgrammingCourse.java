package classes.concrete_classes;

import classes.Course;

public class ProgrammingCourse implements Course {
    private String courseName = "Programming Fundamentals";
    private double basePrice = 149.99;

    @Override
    public void getShortDescriptionAboutCourse() {
        System.out.println("Programming Course designed for beginner programmers");
    }

    @Override
    public void deliverContent() {
        System.out.println("Delivering Programming Content: Variables, functions, loops, and basic algorithms");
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
