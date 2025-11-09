import java.util.List;
import java.util.Scanner;
import java.io.File;

public class Validator {

  // Проверка имени
  public static boolean isValidName(String name) {
    return name != null && name.matches("^[a-zA-Zа-яА-Я]{1,20}$");
  }

  // Проверка номера школы
  public static boolean isValidSchool(int school) {
    return school >= 1 && school <= 99;
  }

  // Проверка балла
  public static boolean isValidScore(int score) {
    return score >= 1 && score <= 100;
  }


  // Проверка целого числа
  public static boolean isValidInteger(String input) {
    if (input == null || input.trim().isEmpty()) {
      return false;
    }
    try {
      Integer.parseInt(input.trim());
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  // Проверка дробного числа
  public static boolean isValidDouble(String input) {
    if (input == null || input.trim().isEmpty()) {
      return false;
    }
    try {
      Double.parseDouble(input.trim());
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  // Проверка списка на целые числа
  public static void validateIntegerList(List<String> inputList) {
    for (String item : inputList) {
      if (!isValidInteger(item)) {
        throw new IllegalArgumentException("Список может содержать только числа: '" + item + "' не является числом");
      }
    }
  }

  // Валидация данных студента
  public static void validateStudentData(String lastName, String firstName, int school, int score) {
    if (!isValidName(lastName)) {
      throw new IllegalArgumentException("Неверная фамилия: " + lastName);
    }
    if (!isValidName(firstName)) {
      throw new IllegalArgumentException("Неверное имя: " + firstName);
    }
    if (!isValidSchool(school)) {
      throw new IllegalArgumentException("Неверный номер школы: " + school);
    }
    if (!isValidScore(score)) {
      throw new IllegalArgumentException("Неверный балл: " + score);
    }
  }

  // Безопасное чтение целого числа
  public static int readValidInt(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      if (isValidInteger(input)) {
        return Integer.parseInt(input);
      } else {
        System.out.println("Ошибка: введите целое число!");
      }
    }
  }

  // Безопасное чтение дробного числа
  public static double readValidDouble(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      if (isValidDouble(input)) {
        return Double.parseDouble(input);
      } else {
        System.out.println("Ошибка: введите число!");
      }
    }
  }

  // Безопасное чтение строки (не пустой)
  public static String readNonEmptyString(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      if (input != null && !input.isEmpty()) {
        return input;
      } else {
        System.out.println("Ошибка: ввод не может быть пустым!");
      }
    }
  }
  // Проверка существования файла
  public static boolean fileExists(String filename) {
    if (filename == null || filename.trim().isEmpty()) {
      return false;
    }
    File file = new File(filename);
    return file.exists() && file.isFile();
  }
}