public class StringReverseRecursive {
    public static void main(String[] args) {
        String test = "Hello";
        System.out.println("Reversed: " + reverse(test));
    }

    public static String reverse(String str) {
        if (str == null || str.length() <= 1) return str; // Base Case
        // Take the first char, move it to the end, and recursively process the substring
        return reverse(str.substring(1)) + str.charAt(0);
    }
}