import java.util.*;
import java.util.function.*;

public class TextPipeline {
    public static void main(String[] args) {
        
        Function<String, String> trim = String::trim;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> removeExtraSpaces = s -> s.replaceAll("\\s+", " ");
        Function<String, String> capitalize = s -> s.substring(0, 1).toUpperCase() + s.substring(1);
        
        Function<String, String> normalize = trim
            .andThen(lower)
            .andThen(removeExtraSpaces)
            .andThen(capitalize);
        
        String[] texts = {
            "  ПРИВЕТ   МИР  ",
            "  JAVA   ЭТО   ИНТЕРЕСНО  ",
            "  ХОРОШО   ПОГУЛЯЛИ  "
        };
        
        System.out.println("=== Нормализация текста ===");
        for (String t : texts) {
            System.out.println("Было: " + t);
            System.out.println("Стало: " + normalize.apply(t));
            System.out.println();
        }
        
        class WordCounter {
            private String text;
            
            public WordCounter(String text) {
                this.text = text;
            }
            
            public Map<String, Integer> count() {
                Map<String, Integer> map = new HashMap<>();
                String[] words = text.toLowerCase().split("\\s+");
                for (String w : words) {
                    map.put(w, map.getOrDefault(w, 0) + 1);
                }
                return map;
            }
            
            public String mostFrequent() {
                Map<String, Integer> map = count();
                String most = "";
                int max = 0;
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if (entry.getValue() > max) {
                        max = entry.getValue();
                        most = entry.getKey();
                    }
                }
                return most;
            }
        }
        
        String sample = "яблоко банан яблоко апельсин банан яблоко";
        WordCounter counter = new WordCounter(sample);
        System.out.println("=== Анализ текста ===");
        System.out.println("Текст: " + sample);
        System.out.println("Частота слов: " + counter.count());
        System.out.println("Самое частое слово: " + counter.mostFrequent());
    }
}