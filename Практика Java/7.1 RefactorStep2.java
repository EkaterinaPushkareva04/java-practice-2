import java.util.*;
import java.util.function.*;

public class RefactorStep2 {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Москва", "Берлин", "Токио", "Нью-Йорк", "Париж");

        cities.sort(Comparator.comparingInt(String::length));

        cities.forEach(System.out::println);

        Function<String, String> toUpper = String::toUpperCase;

        Predicate<String> isLong = s -> s.length() > 5;

        Function<String, String> exclaim = s -> s + "!";

        Supplier<List<String>> listFactory = ArrayList::new;

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}

