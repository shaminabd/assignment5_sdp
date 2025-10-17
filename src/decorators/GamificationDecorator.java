package decorators;

import classes.Course;
import java.util.Scanner;

public class GamificationDecorator extends CourseDecorator {
    private double gamificationFee = 15.00;
    private int points = 0;
    private int level = 1;
    private Scanner scanner = new Scanner(System.in);
    
    public GamificationDecorator(Course course) {
        super(course);
    }
    
    @Override
    public void getShortDescriptionAboutCourse() {
        decoratedCourse.getShortDescriptionAboutCourse();
        System.out.println("Includes gamification features: points, levels, leaderboard, and quiz");
    }
    
    @Override
    public void deliverContent() {
        decoratedCourse.deliverContent();
        System.out.println("Gamification: Earn points for lessons");
        addPoints(10);
        
        System.out.println();
        System.out.println("Quiz Time");
        conductQuiz();
    }
    
    @Override
    public double getCoursePrice() {
        return decoratedCourse.getCoursePrice() + gamificationFee;
    }
    
    public void conductQuiz() {
        String[] questions = getCourseQuestions();
        String[] answers = getCourseAnswers();
        
        System.out.println("Answer these questions to earn points:");
        System.out.println("=====================================");
        
        for (int i = 0; i < questions.length; i++) {
            System.out.println();
            System.out.println("Question " + (i + 1) + ": " + questions[i]);
            System.out.print("Your answer: ");
            String userAnswer = scanner.nextLine().trim().toLowerCase();
            
            if (userAnswer.equals(answers[i].toLowerCase())) {
                System.out.println("Correct! +20 points");
                addPoints(20);
            } else {
                System.out.println("Wrong! The correct answer is: " + answers[i]);
                System.out.println("You still get +5 points for trying!");
                addPoints(5);
            }
        }
        
        System.out.println();
        System.out.println("Quiz completed!");
    }
    
    private String[] getCourseQuestions() {
        String courseName = decoratedCourse.getCourseName().toLowerCase();
        if (courseName.contains("math")) {
            return new String[]{
                "What is 1 + 1?",
                "What is 2 + 2?"
            };
        } else if (courseName.contains("programming")) {
            return new String[]{
                "What is 1 + 1?",
                "What is 2 + 2?"
            };
        } else {
            return new String[]{
                "What is 1 + 1?",
                "What is 2 + 2?"
            };
        }
    }
    
    private String[] getCourseAnswers() {
        String courseName = decoratedCourse.getCourseName().toLowerCase();
        if (courseName.contains("math")) {
            return new String[]{"2", "4"};
        } else if (courseName.contains("programming")) {
            return new String[]{"2", "4"};
        } else {
            return new String[]{"2", "4"};
        }
    }
    
    public void addPoints(int earnedPoints) {
        points += earnedPoints;
        System.out.println("Earned " + earnedPoints + " points! Total: " + points);
        
        if (points >= level * 100) {
            levelUp();
        }
    }
    
    private void levelUp() {
        level++;
        System.out.println("Level up! Now level " + level);
    }
    
    public void showLeaderboard() {
        System.out.println();
        System.out.println("Leaderboard");
        System.out.println("~~~~~~~~~~~");
        System.out.println("1. Student A - 200 points");
        System.out.println("2. Student B - 150 points");
        System.out.println("3. You - " + points + " points (Level " + level + ")");
        System.out.println();
    }
    
    public int getPoints() {
        return points;
    }
    
    public int getLevel() {
        return level;
    }
}
