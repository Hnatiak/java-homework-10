// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.io.IOException;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.stream.Collectors;

// public class Task3 {
//     public static void main(String[] args) {
//         String fileName = "words.txt";
//         Map<String, Integer> wordCount = countWordFrequency(fileName);

//         // Сортуємо за частотою (спочатку частіші)
//         List<Map.Entry<String, Integer>> sorted = wordCount.entrySet()
//                 .stream()
//                 .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
//                 .collect(Collectors.toList());

//         // Виводимо
//         for (Map.Entry<String, Integer> entry : sorted) {
//             System.out.println(entry.getKey() + " " + entry.getValue());
//         }
//     }

//     public static Map<String, Integer> countWordFrequency(String fileName) {
//         Map<String, Integer> map = new HashMap<>();

//         try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
//             String line;
//             while ((line = br.readLine()) != null) {
//                 String[] words = line.trim().split("\\s+");
//                 for (String word : words) {
//                     if (!word.isEmpty()) {
//                         map.put(word, map.getOrDefault(word, 0) + 1);
//                     }
//                 }
//             }
//         } catch (IOException e) {
//             System.out.println("Помилка читання файлу: " + e.getMessage());
//         }
//         return map;
//     }
// }




import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task3 {
    public static void runTask(String fileName) {
        Map<String, Integer> wordCount = countWordFrequency(fileName);
        List<Map.Entry<String, Integer>> sorted = wordCount.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());

        for (Map.Entry<String, Integer> entry : sorted) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

    public static Map<String, Integer> countWordFrequency(String fileName) {
        Map<String, Integer> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(Task3.class.getClassLoader().getResource(fileName).getFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.trim().split("\\s+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        map.put(word, map.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }

        return map;
    }
}