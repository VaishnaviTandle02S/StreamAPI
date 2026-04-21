package StreamAPI.Assignment2;

import java.util.*;
import java.util.stream.Collectors;

public class SortMapByValue {
    public static void main(String[] args) {
        Map<String, Integer> map = Map.of("A", 3, "B", 1, "C", 2);

        Map<String, Integer> result =
                map.entrySet()
                        .stream()
                        .sorted(Map.Entry.comparingByValue()) // sort by value
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (e1, e2) -> e1,
                                LinkedHashMap::new           // preserve sorted order
                        ));

        System.out.println(result);
    }
}
