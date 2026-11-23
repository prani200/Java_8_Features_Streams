import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstUniqueCharacter {

    public static Optional<Character> findFirstUnique(String input) {
        Map<Character, Long> frequency = input.chars()  //an IntStream
                .mapToObj(value -> (char) value) // convert in to characters
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,   //LinkedHashMap for Maintaining the insertion Order
                        Collectors.counting()
                ));

        return frequency.entrySet().stream()
                .filter(entry -> entry.getValue() == 1L)
                .map(Map.Entry::getKey)
                .findFirst();
    }
}

/*The crucial choice is LinkedHashMap. Counting characters is only half the problem: the answer must also respect their original order. A default HashMap does not guarantee that order.

The expected time complexity is O(n), with O(k) additional space for k distinct char values.

*/
