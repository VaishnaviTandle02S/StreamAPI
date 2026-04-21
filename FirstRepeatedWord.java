package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class FirstRepeatedWord {
    public static void main(String[] args) {
        String input = "java is very very powerful";

        String result =
                Arrays.stream(input.toLowerCase().split("\\s+"))
                        .collect(Collectors.groupingBy(
                                w -> w,
                                LinkedHashMap::new,     // preserve order
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(e -> e.getValue() > 1)   // repeated words
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);

        System.out.println("First repeated word: " + result);
    }
}