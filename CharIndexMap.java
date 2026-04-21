package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.*;

public class CharIndexMap {
    public static void main(String[] args) {
        String input = "banana";

        Map<Character, List<Integer>> result =
                IntStream.range(0, input.length())              // 1) indices: 0..n-1
                        .boxed()                               // 2) IntStream → Stream<Integer>
                        .collect(Collectors.groupingBy(
                                i -> input.charAt(i),          // 3) key = character at index i
                                LinkedHashMap::new,            // 4) keep insertion order (optional)
                                Collectors.toList()            // 5) collect indices into List
                        ));

        System.out.println(result);
    }
}
