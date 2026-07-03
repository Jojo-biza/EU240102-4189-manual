import java.io.File;
import java.io.FileReader;
import java.io.IOException;

// Custom Exception for invalid age input
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class ExceptionExercises {
    // Division Handler handling divide by zero
    public static void divide(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero using try-catch.");
        }
    }

    // Custom Exception implementation method
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0 and 150.");
        }
        System.out.println("Valid age: " + age);
    }

    // File Reader & Multiple Catches implementation
    public static void readFile(String filePath) {
        FileReader reader = null;
        try {
            File file = new File(filePath);
            reader = new FileReader(file);
            int data = reader.read();
            System.out.println("First byte read: " + data);
        } catch (IOException e) { // Catches file not found or reading failures
            System.out.println("IO Error: Attempted to read a nonexistent file or stream failed. -> " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Error: Path cannot be null.");
        } finally {
            // Ensures cleanup
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("Reader closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Failed to close reader.");
            }
        }
    }
}