import java.util.*;
import java.util.stream.Collectors;

record Order(String customer, String product, double price, int quantity, String category) {
    double total() { return price * quantity; }
}

public class OrderAnalytics {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
            new Order("Иван", "Ноутбук", 50000, 1, "Электроника"),
            new Order("Мария", "Мышь", 1500, 2, "Электроника"),
            new Order("Иван", "Книга", 800, 3, "Книги"),
            new Order("Пётр", "Телефон", 30000, 1, "Электроника"),
            new Order("Мария", "Наушники", 5000, 1, "Электроника"),
            new Order("Анна", "Ручка", 100, 10, "Канцтовары"),
            new Order("Пётр", "Блокнот", 200, 5, "Канцтовары"),
            new Order("Иван", "Монитор", 25000, 1, "Электроника"),
            new Order("Анна", "Стол", 15000, 1, "Мебель"),
            new Order("Мария", "Стул", 8000, 2, "Мебель")
        );
        
        System.out.println("=== Заказы дороже 5000 руб. ===");
        orders.stream()
            .filter(o -> o.total() > 5000)
            .forEach(o -> System.out.println(o.customer() + ": " + o.product() + " - " + o.total()));
        
        System.out.println("\n=== Уникальные клиенты ===");
        List<String> uniqueCustomers = orders.stream()
            .map(Order::customer)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        System.out.println(uniqueCustomers);
        
        double totalRevenue = orders.stream()
            .mapToDouble(Order::total)
            .sum();
        System.out.printf("\nОбщая выручка: %.2f руб.%n", totalRevenue);
        
        Optional<Order> mostExpensive = orders.stream()
            .max(Comparator.comparingDouble(Order::total));
        mostExpensive.ifPresent(o -> 
            System.out.printf("\nСамый дорогой заказ: %s - %.2f руб.%n", o.product(), o.total()));
        
        System.out.println("\n=== Количество заказов по категориям ===");
        Map<String, Long> categoryCount = orders.stream()
            .collect(Collectors.groupingBy(Order::category, Collectors.counting()));
        categoryCount.forEach((cat, count) -> System.out.println(cat + ": " + count));
        
        System.out.println("\n=== Средняя стоимость по клиентам ===");
        Map<String, Double> avgByCustomer = orders.stream()
            .collect(Collectors.groupingBy(Order::customer, 
                Collectors.averagingDouble(Order::total)));
        avgByCustomer.forEach((customer, avg) -> 
            System.out.printf("%s: %.2f руб.%n", customer, avg));
        
        System.out.println("\n=== Дорогие и дешёвые заказы ===");
        Map<Boolean, List<Order>> partitioned = orders.stream()
            .collect(Collectors.partitioningBy(o -> o.total() > 3000));
        System.out.println("Дорогие (>3000):");
        partitioned.get(true).forEach(o -> System.out.println("  " + o.product()));
        System.out.println("Дешёвые (<=3000):");
        partitioned.get(false).forEach(o -> System.out.println("  " + o.product()));
        
        System.out.println("\n=== Товары дороже 1000 руб. ===");
        orders.stream()
            .filter(o -> o.price() > 1000)
            .map(Order::product)
            .distinct()
            .map(String::toUpperCase)
            .forEach(System.out::println);
    }
}