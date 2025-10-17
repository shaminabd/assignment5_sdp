package decorators;

import classes.Course;

public class MentorSupportDecorator extends CourseDecorator {
    private double mentorFee = 50.00;
    private String mentorName;
    
    public MentorSupportDecorator(Course course) {
        super(course);
        this.mentorName = "Mr. Temirgaly Dinmukhammed";
    }
    
    @Override
    public void getShortDescriptionAboutCourse() {
        decoratedCourse.getShortDescriptionAboutCourse();
        System.out.println("Includes personal mentor support with " + mentorName);
    }
    
    @Override
    public void deliverContent() {
        decoratedCourse.deliverContent();
        System.out.println("Mentor " + mentorName + " is available for questions and guidance about SDP");
    }
    
    @Override
    public double getCoursePrice() {
        return decoratedCourse.getCoursePrice() + mentorFee;
    }
    
    public void scheduleMentorSession() {
        System.out.println();
        System.out.println("Mentor Session Scheduled");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Mentor session scheduled with " + mentorName);
        System.out.println();
    }
    
    public void askMentorQuestion(String question) {
        System.out.println();
        System.out.println("Mentor Q&A");
        System.out.println("~~~~~~~~~~");
        System.out.println("Question: " + question);
        System.out.println(mentorName + " responds: Great question! Let me help you understand this concept...");
        System.out.println();
    }
}
