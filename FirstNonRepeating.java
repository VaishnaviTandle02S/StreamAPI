package StreamAPI.Assignment2;
import java.util.*;
import java.util.stream.Collectors;

public class FirstNonRepeating {
    public static void main(String[] args) {
        String input = "JavaProgramming";

        Character result =
                input.toLowerCase()
                        .chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                c -> c,
                                LinkedHashMap::new,          // maintain order
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(e -> e.getValue() == 1)     // non-repeating
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);

        System.out.println(result);
    }
}
