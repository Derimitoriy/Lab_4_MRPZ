import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String inputFilePath = "C:\\Users\\user\\IdeaProjects\\Lab 4 MRPZ\\src\\input.txt";
        String outputFilePath = "C:\\Users\\user\\IdeaProjects\\Lab 4 MRPZ\\src\\output.txt";

        Scanner scanner = new Scanner(System.in);
        String targetSubstring;
        String replacementSubstring;

        while (true) {
            System.out.print("Введіть підрядок для пошуку: ");
            targetSubstring = scanner.nextLine();

            System.out.print("Введіть підрядок для заміни: ");
            replacementSubstring = scanner.nextLine();

            if (targetSubstring.length() != replacementSubstring.length()) {
                break;
            } else {
                System.out.println("Помилка: підрядки повинні мати різну довжину. Повторіть введення.");
            }
        }

        System.out.println("Відкриття файлів для читання та запису...");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                System.out.println("Зчитано рядок " + lineNumber + ".");

                if (line.contains(targetSubstring)) {
                    String processedLine = line.replace(targetSubstring, replacementSubstring);
                    System.out.println("В рядку " + lineNumber + " виконано заміну.");
                    writer.write(processedLine);
                } else {
                    System.out.println("В рядку " + lineNumber + " підрядок не знайдено, рядок залишено без змін.");
                    writer.write(line);
                }
                writer.newLine();
                lineNumber++;
            }

            System.out.println("Обробку завершено. Результат збережено у файл: " + outputFilePath);

        } catch (IOException e) {
            System.out.println("Помилка при роботі з файлами: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}