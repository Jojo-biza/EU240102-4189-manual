public class DigitSumRecursive {
    public static void main(String[] args) {
        int num = 12345; // 1 + 2 + 3 + 4 + 5 = 15
        System.out.println("Sum of digits for " + num + " is: " + sumDigits(num));
    }

    public static int sumDigits(int n) {
        if (n == 0) return 0; // Base Case
        return (n % 10) + sumDigits(n / 10); // Isolated last digit + recursive remainder
    }
}