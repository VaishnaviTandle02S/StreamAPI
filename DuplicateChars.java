package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateChars {
    public static void main(String[] args) {
        String input = "programming";

        input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)   // duplicates
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
                // .collect(Collectors.toList()); ---> //return as List instead of printing
    }
}
