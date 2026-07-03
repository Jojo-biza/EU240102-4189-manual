import java.util.Arrays;
import java.util.List;

public class ListPrinter {
    
    // Generic placeholder declared before return type
    public static <T> void outputList(List<T> rawList) {
        for (T item : rawList) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alpha", "Beta", "Gamma");
        List<Integer> statuses = Arrays.asList(200, 404, 500);
        
        outputList(names);
        outputList(statuses);
    }
}