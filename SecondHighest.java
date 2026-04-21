package StreamAPI.Assignment2;

import java.util.*;

public class SecondHighest {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 40, 50);

        Integer result =
                numbers.stream()
                        .distinct()                         // remove duplicates
                        .sorted(Comparator.reverseOrder()) // sort descending
                        .skip(1)                           // skip highest
                        .findFirst()                       // get second highest
                        .orElse(null);

        System.out.println("Second highest: " + result);
    }
}
