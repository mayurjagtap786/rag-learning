import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example2 {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,6,3,8,4,9,2,0);

        Map<String,List<Integer>> oddEven = numbers.stream().collect(Collectors.groupingBy(num-> num%2==0 ? "Even": "Odd"));

        System.out.println("odd :"+ oddEven.get("Odd") );
        System.out.println("Even :"+oddEven.get("Even"));
    }
}
