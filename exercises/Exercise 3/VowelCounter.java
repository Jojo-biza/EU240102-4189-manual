import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = input.nextLine().toLowerCase(); // Convert to lowercase to check easily

        int vowelCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            // Check if character matches any vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        System.out.println("Total number of vowels: " + vowelCount);
        input.close();
    }
}


