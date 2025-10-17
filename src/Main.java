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
import bridge.OnlineCourseDelivery;
import bridge.OfflineCourseDelivery;
import bridge.HybridCourseDelivery;
import abstract_factory.CourseFactory;
import abstract_factory.StandardCourseFactory;
import abstract_factory.PremiumCourseFactory;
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
        System.out.println("Available Courses");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("1. Math Course with Mentor + Certificate");
        System.out.println("2. Programming Course with Gamification");
        System.out.println("3. Programming Course with ALL Features");
        System.out.println("4. Math Course (Online Delivery)");
        System.out.println("5. Programming Course (Offline Delivery)");
        System.out.println("6. Math Course (Hybrid Delivery)");
        System.out.println("7. Standard Math Course");
        System.out.println("8. Premium Programming Course");
        System.out.println("9. Custom Course (Choose your own delivery)");
        System.out.println("10. Custom Course (Choose your own decorators)");
        System.out.println("11. Check Balance");
        System.out.println("12. Add Funds");
        System.out.println("13. Exit");
            System.out.println();
            System.out.print("Please choose a course (1-13): ");
            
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
                    
                    System.out.println();
                    System.out.println("Step 1: Mentor Support Feature");
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                    portal.askMentorQuestion(programmingWithAllFeatures, "What's the difference between arrays and lists?");
                    System.out.println();
                    System.out.println("Continue to next feature?");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter choice (1-2): ");
                    int continue1 = scanner.nextInt();
                    scanner.nextLine();
                    if (continue1 == 1) {
                        System.out.println();
                        System.out.println("Step 2: Certificate Feature");
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.println("Certificate will be issued upon completion!");
                        System.out.println();
                        System.out.println("Continue to next feature?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Enter choice (1-2): ");
                        int continue2 = scanner.nextInt();
                        scanner.nextLine();
                        if (continue2 == 1) {
                            System.out.println();
                            System.out.println("Step 3: Gamification Feature");
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.println("Points and leaderboard features activated!");
                            System.out.println();
                            System.out.println("Continue to complete course?");
                            System.out.println("1. Yes");
                            System.out.println("2. No");
                            System.out.print("Enter choice (1-2): ");
                            int continue3 = scanner.nextInt();
                            scanner.nextLine();
                            if (continue3 == 1) {
                                portal.completeCourse(programmingWithAllFeatures);
                            }
                        }
                    }
                    break;
                    
                    
                case 4:
                    System.out.println();
                    System.out.println("Math Course (Online Delivery)");
                    System.out.println("**************************************************************");
                    Course onlineMathCourse = new bridge.BridgeMathCourse(new OnlineCourseDelivery());
                    portal.enrollInCourse(onlineMathCourse);
                    portal.startLearning(onlineMathCourse);
                    portal.completeCourse(onlineMathCourse);
                    break;
                    
                case 5:
                    System.out.println();
                    System.out.println("Programming Course (Offline Delivery)");
                    System.out.println("**************************************************************");
                    Course offlineProgrammingCourse = new bridge.BridgeProgrammingCourse(new OfflineCourseDelivery());
                    portal.enrollInCourse(offlineProgrammingCourse);
                    portal.startLearning(offlineProgrammingCourse);
                    portal.completeCourse(offlineProgrammingCourse);
                    break;
                    
                case 6:
                    System.out.println();
                    System.out.println("Math Course (Hybrid Delivery)");
                    System.out.println("**************************************************************");
                    Course hybridMathCourse = new bridge.BridgeMathCourse(new HybridCourseDelivery());
                    portal.enrollInCourse(hybridMathCourse);
                    portal.startLearning(hybridMathCourse);
                    portal.completeCourse(hybridMathCourse);
                    break;
                    
                case 7:
                    System.out.println();
                    System.out.println("Standard Math Course");
                    System.out.println("**************************************************************");
                    CourseFactory standardFactory = new StandardCourseFactory();
                    Course standardMathCourse = standardFactory.createMathCourse(new OnlineCourseDelivery());
                    portal.enrollInCourse(standardMathCourse);
                    portal.startLearning(standardMathCourse);
                    portal.completeCourse(standardMathCourse);
                    break;
                    
                case 8:
                    System.out.println();
                    System.out.println("Premium Programming Course");
                    System.out.println("**************************************************************");
                    CourseFactory premiumFactory = new PremiumCourseFactory();
                    Course premiumProgrammingCourse = premiumFactory.createProgrammingCourse(new HybridCourseDelivery());
                    portal.enrollInCourse(premiumProgrammingCourse);
                    portal.startLearning(premiumProgrammingCourse);
                    portal.completeCourse(premiumProgrammingCourse);
                    break;
                    
                case 9:
                    System.out.println();
                    System.out.println("Custom Course (Choose your own delivery)");
                    System.out.println("**************************************************************");
                    
                    System.out.println();
                    System.out.println("Choose course type:");
                    System.out.println("1. Math Course");
                    System.out.println("2. Programming Course");
                    System.out.print("Enter choice (1-2): ");
                    int courseType = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println();
                    System.out.println("Choose delivery method:");
                    System.out.println("1. Online Delivery (Free)");
                    System.out.println("2. Offline Delivery (+$15.00)");
                    System.out.println("3. Hybrid Delivery (+$8.00)");
                    System.out.print("Enter choice (1-3): ");
                    int deliveryType = scanner.nextInt();
                    scanner.nextLine();
                    
                    Course customCourse;
                    if (courseType == 1) {
                        if (deliveryType == 1) {
                            customCourse = new bridge.BridgeMathCourse(new OnlineCourseDelivery());
                        } else if (deliveryType == 2) {
                            customCourse = new bridge.BridgeMathCourse(new OfflineCourseDelivery());
                        } else {
                            customCourse = new bridge.BridgeMathCourse(new HybridCourseDelivery());
                        }
                    } else {
                        if (deliveryType == 1) {
                            customCourse = new bridge.BridgeProgrammingCourse(new OnlineCourseDelivery());
                        } else if (deliveryType == 2) {
                            customCourse = new bridge.BridgeProgrammingCourse(new OfflineCourseDelivery());
                        } else {
                            customCourse = new bridge.BridgeProgrammingCourse(new HybridCourseDelivery());
                        }
                    }
                    
                    portal.enrollInCourse(customCourse);
                    portal.startLearning(customCourse);
                    portal.completeCourse(customCourse);
                    break;
                    
                case 10:
                    System.out.println();
                    System.out.println("Custom Course (Choose your own decorators)");
                    System.out.println("**************************************************************");
                    
                    System.out.println();
                    System.out.println("Choose base course:");
                    System.out.println("1. Math Course");
                    System.out.println("2. Programming Course");
                    System.out.print("Enter choice (1-2): ");
                    int baseCourseType = scanner.nextInt();
                    scanner.nextLine();
                    
                    Course baseCourse = (baseCourseType == 1) ? new MathCourse() : new ProgrammingCourse();
                    
                    System.out.println();
                    System.out.println("Choose decorators (you can select multiple):");
                    System.out.println("1. Certificate Decorator (+$25.00)");
                    System.out.println("2. Mentor Support Decorator (+$50.00)");
                    System.out.println("3. Gamification Decorator (+$30.00)");
                    System.out.println("4. No more decorators");
                    System.out.print("Enter choice (1-4): ");
                    
                    Course decoratedCourse = baseCourse;
                    boolean addingDecorators = true;
                    
                    while (addingDecorators) {
                        int decoratorChoice = scanner.nextInt();
                        scanner.nextLine();
                        
                        switch (decoratorChoice) {
                            case 1:
                                decoratedCourse = new CertificateDecorator(decoratedCourse);
                                System.out.println("Certificate decorator added!");
                                break;
                            case 2:
                                decoratedCourse = new MentorSupportDecorator(decoratedCourse);
                                System.out.println("Mentor support decorator added!");
                                break;
                            case 3:
                                decoratedCourse = new GamificationDecorator(decoratedCourse);
                                System.out.println("Gamification decorator added!");
                                break;
                            case 4:
                                addingDecorators = false;
                                break;
                            default:
                                System.out.println("Invalid choice, please try again.");
                        }
                        
                        if (addingDecorators && decoratorChoice >= 1 && decoratorChoice <= 3) {
                            System.out.println();
                            System.out.println("Current course configuration:");
                            System.out.println("Course: " + decoratedCourse.getCourseName());
                            System.out.println("Price: $" + String.format("%.2f", decoratedCourse.getCoursePrice()));
                            System.out.println();
                            System.out.println("Continue adding decorators?");
                            System.out.println("1. Yes, add another decorator");
                            System.out.println("2. No, finish course configuration");
                            System.out.print("Enter choice (1-2): ");
                            
                            int continueChoice = scanner.nextInt();
                            scanner.nextLine();
                            
                            if (continueChoice == 2) {
                                addingDecorators = false;
                            } else if (continueChoice == 1) {
                                System.out.println();
                                System.out.println("Choose next decorator:");
                                System.out.println("1. Certificate Decorator (+$25.00)");
                                System.out.println("2. Mentor Support Decorator (+$50.00)");
                                System.out.println("3. Gamification Decorator (+$30.00)");
                                System.out.println("4. No more decorators");
                                System.out.print("Enter choice (1-4): ");
                            }
                        }
                    }
                    
                    portal.enrollInCourse(decoratedCourse);
                    portal.startLearning(decoratedCourse);
                    
                    System.out.println();
                    System.out.println("Course Features Step-by-Step:");
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                    
                    boolean hasMentor = decoratedCourse instanceof MentorSupportDecorator || 
                                      (decoratedCourse instanceof GamificationDecorator && 
                                       ((GamificationDecorator) decoratedCourse).getDecoratedCourse() instanceof MentorSupportDecorator) ||
                                      (decoratedCourse instanceof CertificateDecorator && 
                                       ((CertificateDecorator) decoratedCourse).getDecoratedCourse() instanceof MentorSupportDecorator);
                    
                    boolean hasCertificate = decoratedCourse instanceof CertificateDecorator || 
                                           (decoratedCourse instanceof GamificationDecorator && 
                                            ((GamificationDecorator) decoratedCourse).getDecoratedCourse() instanceof CertificateDecorator);
                    
                    boolean hasGamification = decoratedCourse instanceof GamificationDecorator;
                    
                    int step = 1;
                    
                    if (hasMentor) {
                        System.out.println("Step " + step + ": Mentor Support Feature");
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        portal.askMentorQuestion(decoratedCourse, "How can I improve my understanding?");
                        System.out.println();
                        System.out.println("Continue to next feature?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Enter choice (1-2): ");
                        int continueMentor = scanner.nextInt();
                        scanner.nextLine();
                        if (continueMentor != 1) {
                            System.out.println("Course completion cancelled.");
                            break;
                        }
                        step++;
                    }
                    
                    if (hasCertificate) {
                        System.out.println();
                        System.out.println("Step " + step + ": Certificate Feature");
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.println("Certificate will be issued upon completion!");
                        System.out.println();
                        System.out.println("Continue to next feature?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Enter choice (1-2): ");
                        int continueCert = scanner.nextInt();
                        scanner.nextLine();
                        if (continueCert != 1) {
                            System.out.println("Course completion cancelled.");
                            break;
                        }
                        step++;
                    }
                    
                    if (hasGamification) {
                        System.out.println();
                        System.out.println("Step " + step + ": Gamification Feature");
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.println("Points and leaderboard features activated!");
                        System.out.println();
                        System.out.println("Continue to complete course?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Enter choice (1-2): ");
                        int continueGam = scanner.nextInt();
                        scanner.nextLine();
                        if (continueGam != 1) {
                            System.out.println("Course completion cancelled.");
                            break;
                        }
                    }
                    
                    portal.completeCourse(decoratedCourse);
                    break;
                    
                case 11:
                    portal.showBalance();
                    break;
                    
                case 12:
                    System.out.println();
                    System.out.print("Enter amount to add: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    portal.addFunds(amount);
                    break;
                    
                case 13:
                    System.out.println();
                    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                    System.out.println("Thank you for exploring our LMS platform made by Chyna!");
                    running = false;
                    break;
                    
                default:
                    System.out.println();
                    System.out.println("Please select from that range: 1-13.");
                    break;
            }
        }
    }
}