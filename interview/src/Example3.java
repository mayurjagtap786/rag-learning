import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example3 {

    public static void main(String[] args) {
        List<String> strings = List.of("Java","Microservices", "SpringBoot", "Kafka");

        Map<String,Integer> mapString = strings.stream()

                .collect(Collectors.toMap(s -> s, String::length));

        Map.Entry<String, Integer> ans = mapString.entrySet()
                .stream().max(Comparator.comparingInt(Map.Entry::getValue)).get();

        System.out.println(ans);
    }
}
