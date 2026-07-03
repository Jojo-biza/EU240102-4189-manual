public class FactorialCalculator {
    public static void main(String[] args) {
        int num = 5;
        System.out.println("Factorial of " + num + " is: " + computeFactorial(num));
    }

    // Iterative method to avoid stack overflow for large numbers
    public static long computeFactorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Number must be non-negative.");
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}