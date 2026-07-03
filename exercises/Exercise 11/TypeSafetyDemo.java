import java.util.ArrayList;

public class TypeSafetyDemo {
    public static void main(String[] args) {
        // --- NON-GENERIC RAW TYPE (UNSAFE) ---
        ArrayList rawList = new ArrayList();
        rawList.add("Valid String");
        rawList.add(100); // Compiles fine, but dangerous

        // Runtime crash if we try to read everything as a String:
        // String str1 = (String) rawList.get(1); // Throws ClassCastException!


        // --- GENERIC CONVERSION (SAFE) ---
        ArrayList<String> safeList = new ArrayList<>();
        safeList.add("Valid String");
        
        // safeList.add(100); 
        // ^ COMPILE-TIME ERROR: Prevents bad data types from entering before code runs!
    }
}