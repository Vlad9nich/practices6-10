import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, -2, 3, -4, 5);
        System.out.println("Исходный список: " + numbers);

        List<Integer> positiveSquares = numbers.stream()
                .filter(n -> n > 0)
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Результат (положительные, возведённые в квадрат): " + positiveSquares);
    }
}