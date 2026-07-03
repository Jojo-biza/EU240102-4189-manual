import java.util.Scanner;

public class CharacterAnalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text for ASCII analysis: ");
        String text = input.nextLine();

        System.out.println("\n--- Character Analysis ---");
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            // Explicitly casting char to int extracts its numerical ASCII value
            int asciiValue = (int) ch; 
            System.out.println("Character: '" + ch + "' -> ASCII: " + asciiValue);
        }
        input.close();
    }
}


