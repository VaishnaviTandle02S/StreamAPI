package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class WordFrequency {
    public static void main(String[] args) {
        String input = "java is easy java is powerful";

        Map<String, Long> result =
                Arrays.stream(input.toLowerCase().split(" "))   // split into words
                        .collect(Collectors.groupingBy(
                                word -> word,                     // group by word
                                Collectors.counting()            // count frequency
                        ));

        System.out.println(result);
    }
}
