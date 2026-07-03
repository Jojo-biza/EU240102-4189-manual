public class MaxElementFinder {
    public static void main(String[] args) {
        int[] numbers = {19, 45, 2, 87, 34, 60};
        
        int max = numbers[0]; // Assume first element is max
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Maximum value: " + max);
    }
}