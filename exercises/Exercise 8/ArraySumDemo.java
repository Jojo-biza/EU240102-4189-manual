public class ArraySumDemo {
    public static void main(String[] args) {
        int[] numbers = {4, 8, 15, 16, 23, 42};
        int total = 0;
        
        // Utilizing modern enhanced for-loop
        for (int num : numbers) {
            total += num;
        }
        System.out.println("Total array sum: " + total);
    }
}