import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task3 {
    public static void main(String[] args) {
        // Пример использования: поиск в текущей директории
        Path startDir = Paths.get("."); 
        String searchName = "test";
        String searchContent = "Hello";

        try {
            System.out.println("Поиск по имени '" + searchName + "':");
            List<Path> foundByName = findFilesByName(startDir, searchName);
            if (foundByName.isEmpty()) {
                System.out.println("Файлы не найдены.");
            } else {
                foundByName.forEach(System.out::println);
            }

            System.out.println("\nПоиск по содержимому '" + searchContent + "':");
            List<Path> foundByContent = findFilesByContent(startDir, searchContent);
            if (foundByContent.isEmpty()) {
                System.out.println("Файлы не найдены.");
            } else {
                foundByContent.forEach(System.out::println);
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Поиск по имени файла (без учета регистра)
    public static List<Path> findFilesByName(Path dir, String fileNamePart) throws IOException {
        try (Stream<Path> stream = Files.walk(dir)) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().toLowerCase()
                            .contains(fileNamePart.toLowerCase()))
                    .collect(Collectors.toList());
        }
    }

    // Поиск по содержимому (только для текстовых файлов)
    public static List<Path> findFilesByContent(Path dir, String contentPart) throws IOException {
        try (Stream<Path> stream = Files.walk(dir)) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".txt") || path.toString().endsWith(".java"))
                    .filter(path -> {
                        try {
                            String content = Files.readString(path);
                            return content.contains(contentPart);
                        } catch (IOException e) {
                            return false;
                        }
                    })
                    .collect(Collectors.toList());
        }
    }
}