import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task1 {
    public static void main(String[] args) {
        String s1 = "hello world";
        String s2 = "aaa bbb cc";
        
        System.out.println("Дано: '" + s1 + "'");
        System.out.println("Результат: " + getMostFrequentChar(s1));
        System.out.println("Дано: '" + s2 + "'");
        System.out.println("Результат: " + getMostFrequentChar(s2));
    }

    public static String getMostFrequentChar(String s) {
        if (s == null || s.isEmpty()) return "[]";

        // Используем Stream API для группировки и подсчета
        Map<Character, Long> frequencyMap = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Находим максимальное значение и берем первый попавшийся ключ
        Map.Entry<Character, Long> maxEntry = frequencyMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        return "['" + maxEntry.getKey() + "', " + maxEntry.getValue() + "]";
    }
}