public class AsteriskGrid {
    public static void main(String[] args) {
        // Outer loop controls rows
        for (int row = 0; row < 5; row++) {
            // Inner loop controls columns
            for (int col = 0; col < 5; col++) {
                System.out.print("* ");
            }
            System.out.println(); // New line after completing a row
        }
    }
}