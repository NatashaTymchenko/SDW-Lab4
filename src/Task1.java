import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Лабораторна робота №4 (Варіант 23) ---");

        System.out.print("Введіть ім'я або шлях до вхідного файлу (наприклад, input.txt): ");
        String inputFile = scanner.nextLine();

        System.out.print("Введіть ім'я або шлях до результуючого файлу (наприклад, output.txt): ");
        String outputFile = scanner.nextLine();

        System.out.println("\n[Інфо] Початок обробки файлу...");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            System.out.println("[Інфо] Файли успішно відкрито. Виконується обробка тексту...");

            String line;
            int lineCount = 0;
            int changedWordsCount = 0;

            Pattern pattern = Pattern.compile("\\p{L}+");

            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                StringBuilder processedLine = new StringBuilder();

                while (matcher.find()) {
                    String word = matcher.group();

                    if (word.length() > 3) {
                        char firstChar = word.charAt(0);
                        char lastChar = word.charAt(word.length() - 1);
                        String middle = word.substring(1, word.length() - 1);

                        String newWord = lastChar + middle + firstChar;

                        matcher.appendReplacement(processedLine, newWord);
                        changedWordsCount++;
                    } else {

                        matcher.appendReplacement(processedLine, word);
                    }
                }
                matcher.appendTail(processedLine);

                writer.write(processedLine.toString());
                writer.newLine();
                lineCount++;
            }

            System.out.println("\n[Інфо] Обробку завершено успішно!");
            System.out.println("[Результат] Опрацьовано рядків: " + lineCount);
            System.out.println("[Результат] Змінено слів: " + changedWordsCount);
            System.out.println("[Результат] Результат збережено у файл: " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("\n[Помилка] Вхідний файл '" + inputFile + "' не знайдено! Перевірте правильність введеного імені.");
        } catch (IOException e) {
            System.out.println("\n[Помилка] Сталася помилка при читанні або записі файлу: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Робота програми завершена.");
        }
    }
}
