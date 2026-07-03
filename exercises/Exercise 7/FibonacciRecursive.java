public class FibonacciRecursive {
    public static void main(String[] args) {
        int n = 6; // Expected output: 8 (Sequence: 0, 1, 1, 2, 3, 5, 8)
        System.out.println("Fibonacci term " + n + " is: " + fibonacci(n));
    }

    public static int fibonacci(int n) {
        if (n <= 0) return 0; // Base Case 1
        if (n == 1) return 1; // Base Case 2
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive Step
    }
}