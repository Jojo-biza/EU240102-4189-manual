import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word to check: ");
        String word = input.nextLine();

        // Clean string (remove case sensitivity)
        String cleanWord = word.toLowerCase();
        String reversed = new StringBuilder(cleanWord).reverse().toString();

        if (cleanWord.equals(reversed)) {
            System.out.println("'" + word + "' is a palindrome.");
        } else {
            System.out.println("'" + word + "' is not a palindrome.");
        }
        input.close();
    }
}
