public class StringRepeater {
    public static void main(String[] args) {
        System.out.println(repeatString("Code", 3));
    }

    public static String repeatString(String str, int n) {
        if (str == null) return null;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}