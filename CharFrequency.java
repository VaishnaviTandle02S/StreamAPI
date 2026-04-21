package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class CharFrequency {
    public static void main(String[] args) {
        String input = "JavaStreamAPI";

        Map<Character, Long> result =
                input.toLowerCase()
                        .chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                c -> c,                  // simpler than Function.identity()
                                Collectors.counting()
                        ));

        result.entrySet()
                .stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .forEach(e -> System.out.println(e.getKey() + " = " + e.getValue()));
    }
}