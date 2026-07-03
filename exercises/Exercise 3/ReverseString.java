import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string to reverse: ");
        String original = input.nextLine();

        // Using StringBuilder's built-in reverse method for efficiency
        String reversed = new StringBuilder(original).reverse().toString();

        System.out.println("Reversed string: " + reversed);
        input.close();
    }
}