class AssertionExercises {

    // 1. Positive Number
    public static void processPositiveNumber(int number) {
        // Assert that a user-input number is positive
        assert number > 0 : "Invalid Input: Number must be positive! Received: " + number;
        System.out.println("Processing valid positive number: " + number);
    }

    // 2. Array Bounds Check
    public static void checkElementAt(int[] arr, int index) {
        assert index >= 0 && index < arr.length : "Array index out of bounds! Index: " + index;
        System.out.println("Element value: " + arr[index]);
    }

    // 3. Invariant Check
    class Course {
        int enrollmentCount;
        int maxCapacity = 50;

        public void enrollStudent() {
            enrollmentCount++;
            // Invariant checking: fields must maintain valid states
            assert enrollmentCount <= maxCapacity : "Invariant Broken: Class size exceeded limit!";
        }
    }

    // 4. Assertion Debugging Demo
    public static void main(String[] args) {
        try {
            processPositiveNumber(-5); // Intentional bug to trigger assert evaluation
        } catch (AssertionError ae) {
            System.out.println("Caught assertion during debugging verification phase: " + ae.getMessage());
        }
    }
}