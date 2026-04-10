import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

enum Genre {
    FICTION("Художественная"),
    SCIENCE("Научная"),
    HISTORY("История"),
    PROGRAMMING("Программирование"),
    ART("Искусство");
    
    private final String russianName;
    
    Genre(String russianName) {
        this.russianName = russianName;
    }
    
    public String getRussianName() { return russianName; }
    
    public static Genre fromString(String name) {
        for (Genre g : values()) {
            if (g.russianName.equals(name) || g.name().equalsIgnoreCase(name)) {
                return g;
            }
        }
        return null;
    }
}

record Book(String title, String author, int year, Genre genre, double price) {
    public Book {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Автор не может быть пустым");
        }
        if (year < 1450 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Некорректный год");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
    }
}

sealed interface LibraryItem permits PhysicalBook, EBook {
    String getInfo();
}

record PhysicalBook(Book book, String shelf) implements LibraryItem {
    @Override
    public String getInfo() {
        return String.format("%s - %s (%d) | Полка: %s | %.2f руб.",
            book.title(), book.author(), book.year(), shelf, book.price());
    }
}

record EBook(Book book, String format, double sizeMB) implements LibraryItem {
    @Override
    public String getInfo() {
        return String.format("%s - %s (%d) | Формат: %s, %.1f MB | %.2f руб.",
            book.title(), book.author(), book.year(), format, sizeMB, book.price());
    }
}

interface Searchable {
    default boolean matches(String query) {
        return toString().toLowerCase().contains(query.toLowerCase());
    }
    
    static <T extends Searchable> List<T> search(List<T> items, String query) {
        return items.stream()
            .filter(item -> item.matches(query))
            .collect(Collectors.toList());
    }
}

class Library {
    private List<LibraryItem> items = new ArrayList<>();
    
    public void add(LibraryItem item) {
        items.add(item);
    }
    
    public void printCatalog() {
        System.out.println("=== Каталог библиотеки ===");
        for (LibraryItem item : items) {
            System.out.println(item.getInfo());
        }
    }
    
    public Map<Genre, List<LibraryItem>> groupByGenre() {
        EnumMap<Genre, List<LibraryItem>> map = new EnumMap<>(Genre.class);
        for (Genre g : Genre.values()) {
            map.put(g, new ArrayList<>());
        }
        for (LibraryItem item : items) {
            Book book = switch (item) {
                case PhysicalBook pb -> pb.book();
                case EBook eb -> eb.book();
            };
            map.get(book.genre()).add(item);
        }
        return map;
    }
    
    public double totalValue() {
        return items.stream()
            .mapToDouble(item -> switch (item) {
                case PhysicalBook pb -> pb.book().price();
                case EBook eb -> eb.book().price();
            })
            .sum();
    }
    
    public Optional<LibraryItem> mostExpensive() {
        return items.stream()
            .max(Comparator.comparingDouble(item -> switch (item) {
                case PhysicalBook pb -> pb.book().price();
                case EBook eb -> eb.book().price();
            }));
    }
    
    public List<String> authorsByGenre(Genre genre) {
        return items.stream()
            .map(item -> switch (item) {
                case PhysicalBook pb -> pb.book();
                case EBook eb -> eb.book();
            })
            .filter(book -> book.genre() == genre)
            .map(Book::author)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        
        Book book1 = new Book("Война и мир", "Толстой", 1869, Genre.FICTION, 1500);
        Book book2 = new Book("Преступление и наказание", "Достоевский", 1866, Genre.FICTION, 1200);
        Book book3 = new Book("Краткая история времени", "Хокинг", 1988, Genre.SCIENCE, 2000);
        Book book4 = new Book("Java Полное руководство", "Шилдт", 2022, Genre.PROGRAMMING, 3500);
        Book book5 = new Book("История России", "Ключевский", 1904, Genre.HISTORY, 1800);
        Book book6 = new Book("Мона Лиза", "Да Винчи", 1503, Genre.ART, 800);
        
        library.add(new PhysicalBook(book1, "A-12"));
        library.add(new PhysicalBook(book2, "A-15"));
        library.add(new EBook(book3, "EPUB", 5.2));
        library.add(new PhysicalBook(book4, "B-03"));
        library.add(new EBook(book5, "PDF", 8.7));
        library.add(new EBook(book6, "MOBI", 2.1));
        
        library.printCatalog();
        
        System.out.println("\n=== Группировка по жанрам ===");
        var grouped = library.groupByGenre();
        for (var entry : grouped.entrySet()) {
            System.out.println(entry.getKey().getRussianName() + ": " + entry.getValue().size() + " книг");
        }
        
        System.out.printf("\nОбщая стоимость: %.2f руб.%n", library.totalValue());
        
        library.mostExpensive().ifPresent(expensive -> 
            System.out.println("Самая дорогая: " + expensive.getInfo()));
        
        System.out.println("\nАвторы в жанре FICTION:");
        library.authorsByGenre(Genre.FICTION).forEach(author -> System.out.println("  " + author));
    }
}