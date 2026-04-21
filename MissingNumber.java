package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.IntStream;

public class MissingNumber {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 5, 6);

        int n = numbers.size() + 1; // since one number is missing

        int expectedSum = IntStream.rangeClosed(1, n).sum();
        int actualSum = numbers.stream().mapToInt(Integer::intValue).sum();

        int missing = expectedSum - actualSum;

        System.out.println("Missing number: " + missing);
    }
}
