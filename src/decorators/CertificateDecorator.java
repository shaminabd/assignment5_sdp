package decorators;

import classes.Course;

public class CertificateDecorator extends CourseDecorator {
    private double certificateFee = 25.00;
    private String studentName;
    
    public CertificateDecorator(Course course) {
        super(course);
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    @Override
    public void getShortDescriptionAboutCourse() {
        decoratedCourse.getShortDescriptionAboutCourse();
        System.out.println("Includes completion certificate");
    }
    
    @Override
    public void deliverContent() {
        decoratedCourse.deliverContent();
        System.out.println("Certificate will be given after course completion");
    }
    
    @Override
    public double getCoursePrice() {
        return decoratedCourse.getCoursePrice() + certificateFee;
    }
    
    public void issueCertificate() {
        System.out.println();
        System.out.println("===============================================");
        System.out.println("           CERTIFICATE OF COMPLETION");
        System.out.println("===============================================");
        System.out.println();
        System.out.println("This is to certify that");
        System.out.println(studentName != null ? studentName : "Unknown Student");
        System.out.println("has successfully completed the course:");
        System.out.println(getCourseName());
        System.out.println();
        System.out.println("Date: " + java.time.LocalDate.now());
        System.out.println("Certificate ID: 1233454567");
        System.out.println();
        System.out.println("Congratulations!");
        System.out.println("===============================================");
        System.out.println();
    }
}