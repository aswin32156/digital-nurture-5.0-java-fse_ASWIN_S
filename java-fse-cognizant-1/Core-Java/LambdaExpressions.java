import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LambdaExpressions {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Charlie", "Alice", "Bob", "Eve", "David");

        System.out.println("Before sorting: " + names);

        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println("After sorting: " + names);
    }
}
