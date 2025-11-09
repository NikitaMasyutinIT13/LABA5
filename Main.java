import java.util.*;
import java.io.*;

public class Main {
  private static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println("=== УЧЕБНЫЙ ПРОЕКТ ===");
    System.out.println("Все данные вводятся с клавиатуры!\n");

    boolean running = true;
    while (running) {
      System.out.println("Выберите задание:");
      System.out.println("1 - Дроби");
      System.out.println("2 - Количество мяуканий");
      System.out.println("3 - Операции со списками");
      System.out.println("4 - Анализ школ (из файла)");
      System.out.println("5 - Анализ текста");
      System.out.println("6 - Операции с очередями");
      System.out.println("7 - Точки и линии");
      System.out.println("8 - Обработка людей");
      System.out.println("0 - Выход");
      System.out.print("Ваш выбор: ");

      String choiceInput = scanner.nextLine().trim();

      if (!Validator.isValidInteger(choiceInput)) {
        System.out.println("Ошибка: введите число от 0 до 8!");
        continue;
      }

      int choice = Integer.parseInt(choiceInput);

      switch (choice) {
        case 1 -> demonstrateFractions();
        case 2 -> demonstrateMeowCounting();
        case 3 -> demonstrateListOperations();
        case 4 -> demonstrateSchoolAnalysisFromFile();
        case 5 -> demonstrateTextAnalysis();
        case 6 -> demonstrateQueueOperations();
        case 7 -> demonstratePointsAndLines();
        case 8 -> demonstratePersonProcessing();
        case 0 -> {
          running = false;
          System.out.println("До свидания!");
        }
        default -> System.out.println("Неверный выбор! Введите число от 0 до 8.");
      }
      System.out.println();
    }
    scanner.close();
  }

  private static void demonstrateFractions() {
    System.out.println("\n=== 1. РАБОТА С ДРОБЯМИ ===");

    try {
      int num1 = Validator.readValidInt(scanner, "Введите числитель первой дроби: ");
      int den1 = Validator.readValidInt(scanner, "Введите знаменатель первой дроби: ");

      Fraction fraction1 = new Fraction(num1, den1);
      System.out.println("Дробь 1: " + fraction1 + " = " + fraction1.getDecimalValue());

      int num2 = Validator.readValidInt(scanner, "Введите числитель второй дроби: ");
      int den2 = Validator.readValidInt(scanner, "Введите знаменатель второй дроби: ");

      Fraction fraction2 = new Fraction(num2, den2);
      System.out.println("Дробь 2: " + fraction2 + " = " + fraction2.getDecimalValue());

      System.out.println("Дроби равны: " + fraction1.equals(fraction2));

    } catch (Exception e) {
      System.out.println("Ошибка: " + e.getMessage());
    }
  }

  private static void demonstrateMeowCounting() {
    System.out.println("\n=== 2. КОЛИЧЕСТВО МЯУКАНИЙ ===");

    String catName = Validator.readNonEmptyString(scanner, "Введите имя кота: ");

    Cat originalCat = new Cat(catName);
    CountCat countingCat = new CountCat(originalCat);

    System.out.println("Создан: " + originalCat);

    int meowCount = Validator.readValidInt(scanner, "Сколько раз должен мяукать кот? ");

    List<Meowable> meowableList = new ArrayList<>();
    meowableList.add(countingCat);

    MeowService.makeAllMeow(meowableList, meowCount);

    System.out.println("Кот мяукал: " + countingCat.getMeowCount() + " раз(а)");
  }
  private static void demonstrateListOperations() {
    System.out.println("\n=== 3. ОПЕРАЦИИ СО СПИСКАМИ ===");

    List<String> list1 = new ArrayList<>();
    List<String> list2 = new ArrayList<>();

    System.out.println("Заполнение первого списка L1:");
    int n1 = Validator.readValidInt(scanner, "Сколько элементов в L1? ");

    System.out.println("Введите " + n1 + " элементов:");
    for (int i = 0; i < n1; i++) {
      String input = Validator.readNonEmptyString(scanner, "Элемент " + (i + 1) + ": ");

      if (!Validator.isValidInteger(input)) {
        System.out.println("Ошибка: '" + input + "' не является целым числом! Повторите ввод.");
        i--;
        continue;
      }
      list1.add(input);
    }

    System.out.println("Заполнение второго списка L2:");
    int n2 = Validator.readValidInt(scanner, "Сколько элементов в L2? ");

    System.out.println("Введите " + n2 + " элементов:");
    for (int i = 0; i < n2; i++) {
      String input = Validator.readNonEmptyString(scanner, "Элемент " + (i + 1) + ": ");

      if (!Validator.isValidInteger(input)) {
        System.out.println("Ошибка: '" + input + "' не является целым числом! Повторите ввод.");
        i--;
        continue;
      }
      list2.add(input);
    }

    try {
      List<Integer> result = ListOperations.getUniqueElementsFromStrings(list1, list2);

      List<Integer> intList1 = new ArrayList<>();
      List<Integer> intList2 = new ArrayList<>();
      for (String item : list1) intList1.add(Integer.parseInt(item));
      for (String item : list2) intList2.add(Integer.parseInt(item));

      System.out.println("L1: " + intList1);
      System.out.println("L2: " + intList2);
      System.out.println("Элементы из L1, не входящие в L2: " + result);
    } catch (Exception e) {
      System.out.println("Ошибка: " + e.getMessage());
    }
  }

  private static void demonstrateSchoolAnalysisFromFile() {
    System.out.println("\n=== 4. АНАЛИЗ ШКОЛ (ИЗ ФАЙЛА) ===");

    String filename = "C:/Users/Lenovo/IdeaProjects/untitled/src/student.txt";

    System.out.println("Чтение данных из файла: " + filename);

    SchoolAnalysis analysis = new SchoolAnalysis();

    try {
      analysis.loadFromFile(filename);
      System.out.println("Загружено учеников: " + analysis.getStudentCount());

      Set<Integer> schools = analysis.findSchoolsAboveAverage();
      if (schools.isEmpty()) {
        System.out.println("Нет школ с баллом выше среднего по району");
      } else {
        System.out.println("Школы с баллом выше среднего: " + schools);
      }
    } catch (FileNotFoundException e) {
      System.out.println("Файл не найден: " + filename);
      System.out.println("Создайте файл 'students.txt' в формате:");
      System.out.println("Фамилия Имя Школа Балл");
      System.out.println("Например:");
      System.out.println("Иванов Сергей 50 87");
      System.out.println("Петров Алексей 50 92");
      System.out.println("Сидоров Дмитрий 87 78");
    } catch (Exception e) {
      System.out.println("Ошибка при анализе: " + e.getMessage());
    }
  }

  private static void demonstrateTextAnalysis() {
    System.out.println("\n=== 5. АНАЛИЗ ТЕКСТА ===");

    String text = Validator.readNonEmptyString(scanner, "Введите текст: ");

    Set<Character> uniqueChars = TextAnalysis.findUniqueCharacters(text);
    System.out.println("Текст: " + text);
    System.out.println("Символы в одном слове: " + uniqueChars);
  }

  private static void demonstrateQueueOperations() {
    System.out.println("\n=== 6. ОПЕРАЦИИ С ОЧЕРЕДЯМИ ===");

    Queue<Integer> queue = new LinkedList<>();

    int n = Validator.readValidInt(scanner, "Сколько элементов в очереди? ");

    System.out.println("Введите " + n + " элементов:");
    for (int i = 0; i < n; i++) {
      int element = Validator.readValidInt(scanner, "Элемент " + (i + 1) + ": ");
      queue.add(element);
    }

    System.out.println("Исходная очередь: " + queue);
    Queue<Integer> reversed = QueueOperations.reverseQueue(new LinkedList<>(queue));
    System.out.println("Перевернутая очередь: " + reversed);
  }

  private static void demonstratePointsAndLines() {
    System.out.println("\n=== 7. ТОЧКИ И ЛИНИИ ===");

    List<Point> points = new ArrayList<>();

    int n = Validator.readValidInt(scanner, "Сколько точек? ");

    System.out.println("Введите координаты точек:");
    for (int i = 0; i < n; i++) {
      System.out.println("Точка " + (i + 1) + ":");
      double x = Validator.readValidDouble(scanner, "  x: ");
      double y = Validator.readValidDouble(scanner, "  y: ");
      points.add(new Point(x, y));
    }

    Set<Point> uniquePoints = new HashSet<>(points);
    points = new ArrayList<>(uniquePoints);

    points.sort((p1, p2) -> Double.compare(p1.getX(), p2.getX()));

    for (Point p : points) {
      if (p.getY() < 0) {
        p.setY(-p.getY());
      }
    }

    Polyline polyline = new Polyline(points);
    System.out.println("Ломаная линия: " + polyline);

    if (points.size() >= 2) {
      Line line = new Line(points.get(0), points.get(points.size() - 1));
      System.out.println("Линия от первой до последней точки: " + line);
    }
  }

  private static void demonstratePersonProcessing() {
    System.out.println("\n=== 8. ОБРАБОТКА ЛЮДЕЙ (ИЗ ФАЙЛА) ===");

    String filename = "C:/Users/Lenovo/IdeaProjects/untitled/src/people.txt";

    System.out.println("Чтение данных из файла: " + filename);

    try {
      Map<Integer, List<String>> result = PersonProcessor.processPeopleFromFile(filename);

      System.out.println("\nРезультат группировки:");
      if (result.isEmpty()) {
        System.out.println("Нет данных для отображения");
      } else {
        for (int number : result.keySet()) {
          System.out.println(number + ": " + result.get(number));
        }
      }

    } catch (FileNotFoundException e) {
      System.out.println("Файл не найден: " + filename);
      System.out.println("Создайте файл 'people.txt' в формате:");
      System.out.println("Имя:Номер");
      System.out.println("Например:");
      System.out.println("Вася:5");
      System.out.println("Петя:3");
      System.out.println("Аня:5");
    } catch (IOException e) {
      System.out.println("Ошибка чтения файла: " + e.getMessage());
    }
  }
}