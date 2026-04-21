package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String input = "JavaProgramming";

        String result =
                input.chars()
                        .mapToObj(c -> (char) c)
                        .distinct()                         // removes duplicates (keeps order)
                        .map(String::valueOf)
                        .collect(Collectors.joining());

        System.out.println(result);
    }
}