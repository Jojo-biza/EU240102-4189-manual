public class MultiplicationTable {
    public static void main(String[] args) {
        int target = 7;
        System.out.println("Multiplication Table for " + target + ":");
        for (int i = 1; i <= 12; i++) {
            System.out.println(target + " x " + i + " = " + (target * i));
        }
    }
}