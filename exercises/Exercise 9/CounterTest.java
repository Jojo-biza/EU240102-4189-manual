class Counter {
    // Static variable is shared across all class instances
    private static int instanceCount = 0;

    public Counter() {
        instanceCount++;
    }

    public static int getInstanceCount() {
        return instanceCount;
    }
}

public class CounterTest {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();
        System.out.println("Total instances created: " + Counter.getInstanceCount());
    }
}