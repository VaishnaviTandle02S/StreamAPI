package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class EvenOddPartition {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

//        Map<Boolean, List<Integer>> result =
//                numbers.stream()
//                        .collect(Collectors.partitioningBy(
//                                n -> n % 2 == 0   // true → even, false → odd
//                        ));

        Map<Boolean, Long> count =
                numbers.stream()
                        .collect(Collectors.partitioningBy(
                                n -> n % 2 == 0,
                                Collectors.counting()
                        ));

        System.out.println("Even: " + count.get(true));
        System.out.println("Odd: " + count.get(false));
    }
}