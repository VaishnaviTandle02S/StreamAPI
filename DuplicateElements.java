package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 1);

        numbers.stream()
                .collect(Collectors.groupingBy(
                        n -> n,                    // group by number
                        Collectors.counting()     // count occurrences
                ))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)   // duplicates only
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
    }
}
