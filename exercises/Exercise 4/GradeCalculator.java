import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter exam score (0 - 100): ");
        int score = input.nextInt();
        
        char grade;

        // Following the recommended 'else if' structure to prevent redundant checks
        if (score >= 70 && score <= 100) {
            grade = 'A';
        } else if (score >= 60) {
            grade = 'B';
        } else if (score >= 50) {
            grade = 'C';
        } else if (score >= 45) {
            grade = 'D';
        } else if (score >= 40) {
            grade = 'E';
        } else if (score >= 0 && score < 40) {
            grade = 'F';
        } else {
            System.out.println("Invalid score entered.");
            input.close();
            return;
        }

        System.out.println("Assigned Grade: " + grade);
        input.close();
    }
}