import java.util.*;
import java.io.*;

public class PersonProcessor {

  // Метод для обработки данных из файла
  public static Map<Integer, List<String>> processPeopleFromFile(String filename) throws IOException {
    Map<Integer, List<String>> result = new HashMap<>();
    BufferedReader reader = new BufferedReader(new FileReader(filename));
    String line;

    while ((line = reader.readLine()) != null) {
      processLine(line, result);
    }
    reader.close();

    return result;
  }

  // Обработка строки
  private static void processLine(String line, Map<Integer, List<String>> result) {
    if (line.contains(":")) {
      String[] parts = line.split(":");
      if (parts.length == 2 && !parts[1].trim().isEmpty()) {
        try {
          String name = parts[0].trim();
          int number = Integer.parseInt(parts[1].trim());

          if (!name.isEmpty()) {
            name = formatName(name);

            if (!result.containsKey(number)) {
              result.put(number, new ArrayList<>());
            }
            result.get(number).add(name);
          }
        } catch (NumberFormatException e) {
          System.out.println("Ошибка: некорректный номер в строке '" + line + "'");
        }
      }
    }
  }

  private static String formatName(String name) {
    if (name == null || name.isEmpty()) {
      return name;
    }
    return name.substring(0, 1).toUpperCase() +
            name.substring(1).toLowerCase();
  }
}