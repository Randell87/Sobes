import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateAndConcat {

    public static String removeDuplicatesAndConcat(String[] arr) {
        if (arr == null || arr.length == 0) {
            return "";
        }

        Set<String> unique = new LinkedHashSet<>();
        for (String s : arr) {
            if (s != null) {
                unique.add(s);
            }
        }

        StringBuilder result = new StringBuilder();
        for (String s : unique) {
            result.append(s);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String[] input1 = {"яблоко", "банан", "яблоко", "апельсин", "банан"};
        System.out.println("Результат 1: " + removeDuplicatesAndConcat(input1));
    }
}

