import classes.Course;
import classes.Student;
import classes.concrete_classes.MathCourse;
import classes.concrete_classes.ProgrammingCourse;
import decorators.CertificateDecorator;
import decorators.GamificationDecorator;
import decorators.MentorSupportDecorator;
import facade.StudentPortalFacade;
import adapter.TengeAdapter;
import adapter.RubleAdapter;
import adapter.DollarAdapter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("ONLINE EDUCATION PLATFORM by Abdullayev Shynggys SE-2409");
        System.out.println("--------------------------------------------------------");
        System.out.println();
        
        System.out.println("Welcome! Please enter your name:");
        String studentName = scanner.nextLine();
        
        System.out.println("Please enter your email:");
        String studentEmail = scanner.nextLine();
        
        System.out.println();
        System.out.println("Choose your currency:");
        System.out.println("1. Kazakhstani Tenge (₸)");
        System.out.println("2. Russian Ruble (₽)");
        System.out.println("3. US Dollar ($)");
        System.out.print("Enter choice (1-3): ");
        
        int currencyChoice = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println();
        System.out.print("Enter your initial balance: ");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine();
        
        StudentPortalFacade portal = new StudentPortalFacade();
        Student student;
        
        switch (currencyChoice) {
            case 1:
                student = new Student(studentName, studentEmail, initialBalance, new TengeAdapter());
                break;
            case 2:
                student = new Student(studentName, studentEmail, initialBalance, new RubleAdapter());
                break;
            case 3:
                student = new Student(studentName, studentEmail, initialBalance, new DollarAdapter());
                break;
            default:
                System.out.println("Invalid choice, defaulting to USD");
                student = new Student(studentName, studentEmail, initialBalance, new DollarAdapter());
        }
        
        portal.loginStudent(student);
        
        System.out.println();
        System.out.println("Assignment 5 SDP");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        
        Course mathCourse = new MathCourse();
        Course programmingCourse = new ProgrammingCourse();
        
        Course mathWithMentorAndCertificate = new MentorSupportDecorator(
            new CertificateDecorator(mathCourse)
        );
        
        Course programmingWithGamification = new GamificationDecorator(programmingCourse);
        
        Course programmingWithAllFeatures = new GamificationDecorator(
            new CertificateDecorator(
                new MentorSupportDecorator(new ProgrammingCourse())
            )
        );
        
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Assignment requirements to choose from");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("1. Math Course with Mentor + Certificate");
            System.out.println("2. Programming Course with Gamification");
            System.out.println("3. Programming Course with ALL Features");
            System.out.println("4. Check Balance");
            System.out.println("5. Add Funds");
            System.out.println("6. Exit");
            System.out.println();
            System.out.print("Please choose a task to execute (1-6): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.println();
                    System.out.println("Math Course with Mentor + Certificate");
                    System.out.println("**************************************************************");
                    portal.enrollInCourse(mathWithMentorAndCertificate);
                    portal.startLearning(mathWithMentorAndCertificate);
                    portal.askMentorQuestion(mathWithMentorAndCertificate, "How do I solve quadratic equations?");
                    portal.completeCourse(mathWithMentorAndCertificate);
                    break;
                    
                case 2:
                    System.out.println();
                    System.out.println("Programming Course with Gamification");
                    System.out.println("**************************************************************");
                    portal.enrollInCourse(programmingWithGamification);
                    portal.startLearning(programmingWithGamification);
                    portal.completeCourse(programmingWithGamification);
                    break;
                    
                case 3:
                    System.out.println();
                    System.out.println("Programming Course with ALL Features");
                    System.out.println("**************************************************************");
                    portal.enrollInCourse(programmingWithAllFeatures);
                    portal.startLearning(programmingWithAllFeatures);
                    portal.askMentorQuestion(programmingWithAllFeatures, "What's the difference between arrays and lists?");
                    portal.completeCourse(programmingWithAllFeatures);
                    break;
                    
                case 4:
                    portal.showBalance();
                    break;
                    
                case 5:
                    System.out.println();
                    System.out.print("Enter amount to add: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    portal.addFunds(amount);
                    break;
                    
                case 6:
                    System.out.println();
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                    System.out.println("Thank you for exploring our LMS platform made by Chyna!");
                    running = false;
                    break;
                    
                default:
                    System.out.println();
                    System.out.println("Please select from that range: 1, 2, 3, 4, 5, or 6.");
                    break;
            }
        }
    }
}