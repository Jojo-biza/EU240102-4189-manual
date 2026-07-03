import java.util.Scanner;
import java.util.Random;

public class NumberGuesser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int targetNumber = random.nextInt(100) + 1; // Number between 1 and 100
        int userGuess = 0;
        
        System.out.println("I have picked a random number between 1 and 100. Try to guess it!");

        while (userGuess != targetNumber) {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            
            if (userGuess < targetNumber) {
                System.out.println("Too low! Try again.");
            } else if (userGuess > targetNumber) {
                System.out.println("Too high! Try again.");
            }
        }

        System.out.println("Spot on! You guessed the correct number: " + targetNumber);
        scanner.close();
    }
}