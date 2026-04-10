import java.util.*;
import java.util.function.*;

public class RefactorStep1 {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Москва", "Берлин", "Токио", "Нью-Йорк", "Париж");

        cities.sort((a, b) -> Integer.compare(a.length(), b.length()));

        cities.forEach(city -> System.out.println(city));

        Function<String, String> toUpper = s -> s.toUpperCase();

        Predicate<String> isLong = s -> s.length() > 5;

        Function<String, String> exclaim = s -> s + "!";

        Supplier<List<String>> listFactory = () -> new ArrayList<>();

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}