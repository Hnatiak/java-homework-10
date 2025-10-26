import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Task2 {

    public static void runTask(String inputFile, String outputFile) {
        List<User> users = readUsersFromFile(inputFile);
        String resourcePath = "src/main/resources/" + outputFile;
        writeUsersToJson(users, resourcePath);
        System.out.println("Дані записано у " + resourcePath + " у форматі JSON.");
    }

    public static List<User> readUsersFromFile(String fileName) {
        List<User> users = new ArrayList<>();

        // Використовуємо ClassLoader для доступу до resources
        try (InputStream is = Task2.class.getClassLoader().getResourceAsStream(fileName)) {

            if (is == null) {
                System.out.println("Не знайдено файл у resources: " + fileName);
                return users;
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                // Пропускаємо заголовок
                String header = br.readLine();

                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.trim().split("\\s+");
                    if (parts.length == 2) {
                        try {
                            int age = Integer.parseInt(parts[1]);
                            users.add(new User(parts[0], age));
                        } catch (NumberFormatException e) {
                            // Пропускаємо рядки, де другий елемент не число
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }

        return users;
    }

    public static void writeUsersToJson(List<User> users, String outputFile) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(outputFile)) {
            gson.toJson(users, writer);
        } catch (IOException e) {
            System.out.println("Помилка запису файлу: " + e.getMessage());
        }
    }
}

// Клас User
class User {
    String name;
    int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
}