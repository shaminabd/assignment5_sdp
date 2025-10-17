package facade;

import classes.Course;
import classes.Student;
import decorators.CertificateDecorator;
import decorators.GamificationDecorator;
import decorators.MentorSupportDecorator;

import java.util.ArrayList;
import java.util.List;

public class StudentPortalFacade {
    private Student currentStudent;
    private List<Course> enrolledCourses;
    private List<Course> completedCourses;
    
    public StudentPortalFacade() {
        this.enrolledCourses = new ArrayList<>();
        this.completedCourses = new ArrayList<>();
    }
    
    public void loginStudent(Student student) {
        this.currentStudent = student;
        System.out.println("Welcome to the Learning Management System, " + student.getName() + "!");
        System.out.println("Email: " + student.getEmail());
        System.out.println("Currency: " + student.getCurrencyAdapter().getCurrencyName());
        System.out.println("Balance: " + student.getBalanceString());
        System.out.println("--------------------------------------------------------");
    }
    
    public void enrollInCourse(Course course) {
        if (currentStudent == null) {
            System.out.println("ERROR: Please login first!");
            return;
        }
        
        double coursePriceUSD = course.getCoursePrice();
        double coursePriceLocal = coursePriceUSD / currentStudent.getCurrencyAdapter().convertToUSD(1.0);
        
        System.out.println();
        System.out.println("Course Enrollment");
        System.out.println("~~~~~~~~~~~~~~~~~");
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Price: $" + String.format("%.2f", coursePriceUSD) + " USD");
        System.out.println("Price in your currency: " + String.format("%.2f", coursePriceLocal) + " " + currentStudent.getCurrencyAdapter().getCurrencySymbol());
        System.out.println("Your balance: " + currentStudent.getBalanceString());
        
        if (!currentStudent.canAfford(coursePriceUSD)) {
            System.out.println("Insufficient funds!");
            System.out.println("You need " + String.format("%.2f", coursePriceLocal) + " " + currentStudent.getCurrencyAdapter().getCurrencySymbol() + " but only have " + currentStudent.getBalanceString());
            return;
        }
        
        currentStudent.deductBalance(coursePriceUSD);
        enrolledCourses.add(course);
        
        System.out.println("Enrolled!");
        System.out.println("Balance: " + currentStudent.getBalanceString());
        System.out.println();
        System.out.println("Course Description:");
        course.getShortDescriptionAboutCourse();
        System.out.println("--------------------------------------------------------");
    }
    
    public void startLearning(Course course) {
        if (currentStudent == null) {
            System.out.println("Please login first!");
            return;
        }
        
        if (!enrolledCourses.contains(course)) {
            System.out.println("You are not enrolled in this course!");
            return;
        }
        
        System.out.println();
        System.out.println("Learning Session");
        System.out.println("~~~~~~~~~~~~~~~");
        System.out.println("Starting learning session for: " + course.getCourseName());
        System.out.println("Student: " + currentStudent.getName());
        System.out.println();
        
        course.deliverContent();
        System.out.println();
        
        if (course instanceof GamificationDecorator) {
            ((GamificationDecorator) course).showLeaderboard();
            System.out.println();
        }
        
        if (course instanceof MentorSupportDecorator) {
            ((MentorSupportDecorator) course).scheduleMentorSession();
            System.out.println();
        }
        
        System.out.println("--------------------------------------------------------");
    }
    
    public void completeCourse(Course course) {
        if (currentStudent == null) {
            System.out.println("Please login first!");
            return;
        }
        
        if (!enrolledCourses.contains(course)) {
            System.out.println("You are not enrolled in this course!");
            return;
        }
        
        System.out.println();
        System.out.println("Course completion");
        System.out.println("~~~~~~~~~~~~~~~~~");
        System.out.println("Congratulations! Course completed: " + course.getCourseName());
        System.out.println("Student: " + currentStudent.getName());
        System.out.println();
        
        course.deliverContent();
        System.out.println();
        
        setStudentNameInCertificate(course, currentStudent.getName());
        issueCertificateIfPresent(course);
        
        if (course instanceof GamificationDecorator) {
            ((GamificationDecorator) course).addPoints(50);
            ((GamificationDecorator) course).showLeaderboard();
            System.out.println();
        }
        
        enrolledCourses.remove(course);
        completedCourses.add(course);
        
        System.out.println("Completion notification sent to: " + currentStudent.getEmail());
        System.out.println("--------------------------------------------------------");
    }
    
    public void showStudentProgress() {
        if (currentStudent == null) {
            System.out.println("Please login first!");
            return;
        }
        
        System.out.println("Progress Report for " + currentStudent.getName());
        System.out.println("=====================================");
        System.out.println("Enrolled Courses: " + enrolledCourses.size());
        for (Course course : enrolledCourses) {
            System.out.println("  - " + course.getCourseName());
        }
        
        System.out.println("Completed Courses: " + completedCourses.size());
        for (Course course : completedCourses) {
            System.out.println("  - " + course.getCourseName());
        }
        System.out.println("=====================================");
    }
    
    private void setStudentNameInCertificate(Course course, String studentName) {
        if (course instanceof CertificateDecorator) {
            ((CertificateDecorator) course).setStudentName(studentName);
        } else if (course instanceof GamificationDecorator) {
            setStudentNameInCertificate(((GamificationDecorator) course).getDecoratedCourse(), studentName);
        } else if (course instanceof MentorSupportDecorator) {
            setStudentNameInCertificate(((MentorSupportDecorator) course).getDecoratedCourse(), studentName);
        }
    }
    
    private void issueCertificateIfPresent(Course course) {
        if (course instanceof CertificateDecorator) {
            ((CertificateDecorator) course).issueCertificate();
        } else if (course instanceof GamificationDecorator) {
            issueCertificateIfPresent(((GamificationDecorator) course).getDecoratedCourse());
        } else if (course instanceof MentorSupportDecorator) {
            issueCertificateIfPresent(((MentorSupportDecorator) course).getDecoratedCourse());
        }
    }
    
    public void askMentorQuestion(Course course, String question) {
        if (course instanceof MentorSupportDecorator) {
            ((MentorSupportDecorator) course).askMentorQuestion(question);
        } else if (course instanceof GamificationDecorator) {
            askMentorQuestion(((GamificationDecorator) course).getDecoratedCourse(), question);
        } else if (course instanceof CertificateDecorator) {
            askMentorQuestion(((CertificateDecorator) course).getDecoratedCourse(), question);
        } else {
            System.out.println("This course doesn't include mentor support!");
        }
    }
    
    public void showBalance() {
        if (currentStudent == null) {
            System.out.println("Please login first!");
            return;
        }
        
        System.out.println();
        System.out.println("Account balance");
        System.out.println("~~~~~~~~~~~~~~~");
        System.out.println("Student: " + currentStudent.getName());
        System.out.println("Currency: " + currentStudent.getCurrencyAdapter().getCurrencyName());
        System.out.println("Balance: " + currentStudent.getBalanceString());
        System.out.println("--------------------------------------------------------");
    }
    
    public void addFunds(double amount) {
        if (currentStudent == null) {
            System.out.println("ERROR: Please login first!");
            return;
        }
        
        currentStudent.addBalance(amount);
        System.out.println();
        System.out.println("Funds Added");
        System.out.println("~~~~~~~~~~~");
        System.out.println("Added: " + String.format("%.2f", amount) + " " + currentStudent.getCurrencyAdapter().getCurrencySymbol());
        System.out.println("New balance: " + currentStudent.getBalanceString());
        System.out.println("--------------------------------------------------------");
    }
}
