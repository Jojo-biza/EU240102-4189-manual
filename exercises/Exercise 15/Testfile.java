import java.io.*;
import java.util.Scanner;

class TextFileIOExercises {

    // 1. Word Counter
    public static int countWords(String filename) {
        int wordCount = 0;
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File does not exist.");
            return 0;
        }

        try (Scanner scanner = new Scanner(file)) { // try-with-resources
            while (scanner.hasNext()) {
                scanner.next();
                wordCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return wordCount;
    }

    // 2. File Copier
    public static void copyFile(String sourcePath, String destPath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(sourcePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(destPath))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("Copy error: " + e.getMessage());
        }
    }

    // 3. Student Records (Write, Read, and Display)
    public static void saveAndDisplayRecords(String filename) {
        // Writing records
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            out.println("Alice,92.5");
            out.println("Bob,85.0");
            out.println("Charlie,78.0");
        } catch (IOException e) {
            System.out.println("Writing error: " + e.getMessage());
        }

        // Reading and displaying records
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("--- Student Records ---");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    System.out.println("Student: " + parts[0] + " | Grade: " + parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }

    // 4. Append Mode
    public static void appendToFile(String filename, String data) {
        // Passing 'true' to FileWriter enables append mode
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(data);
            writer.newLine();
            System.out.println("Data appended securely without overwriting.");
        } catch (IOException e) {
            System.out.println("Append error: " + e.getMessage());
        }
    }
}