import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a day of the week (e.g., Monday): ");
        String day = input.next();

        // Using switch statement with Strings (Supported in Java 7+)
        switch (day.toLowerCase()) {
            case "monday":
                System.out.println("Start of the week! Time to focus.");
                break;
            case "tuesday":
            case "wednesday":
            case "thursday":
                System.out.println("Mid-week development grind.");
                break;
            case "friday":
                System.out.println("Friday! Wrapping up tasks and code audits.");
                break;
            case "saturday":
            case "sunday":
                System.out.println("Weekend! Rest, reset, and recover.");
                break;
            default:
                System.out.println("That's not a recognized day. Double-check your spelling!");
                break;
        }
        input.close();
    }
}