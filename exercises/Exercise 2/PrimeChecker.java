public class PrimeChecker {
    public static void main(String[] args) {
        int num = 29;
        System.out.println("Is " + num + " prime? " + isPrime(num));
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false; // Rule out even numbers quickly
        
        // Check odd factors up to the square root of n
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}