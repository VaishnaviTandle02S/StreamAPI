package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class VowelConsonantCount {
    public static void main(String[] args) {
        String input = "hello world";

        Map<Boolean, Long> result =
                input.toLowerCase()
                        .chars()
                        .mapToObj(c -> (char) c)
                        .filter(Character::isLetter)
                        .collect(Collectors.partitioningBy(
                                c -> "aeiou".indexOf(c) != -1,
                                Collectors.counting()
                        ));

        System.out.println("Vowels = " + result.get(true));
        System.out.println("Consonants = " + result.get(false));
    }
}




