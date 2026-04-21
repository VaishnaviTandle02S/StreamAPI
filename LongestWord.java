package StreamAPI.Assignment2;

import java.util.*;

public class LongestWord {
    public static void main(String[] args) {
        String input = "java stream api is powerful";

        String longest =
                Arrays.stream(input.split(" "))   // split("\\s+")) --> handles extra spaces ,split into words
                        .max(Comparator.comparingInt(String::length)) // compare by length
                        .orElse("");                           // default if empty

        System.out.println(longest);
    }
}
