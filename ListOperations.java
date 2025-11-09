import java.util.*;

public class ListOperations {
  public static <T> List<T> getUniqueElements(List<T> list1, List<T> list2) {
    Set<T> set1 = new HashSet<>(list1);
    Set<T> set2 = new HashSet<>(list2);

    List<T> result = new ArrayList<>();
    for (T element : set1) {
      if (!set2.contains(element)) {
        result.add(element);
      }
    }
    return result;
  }

  // Перегруженный метод для работы со строками и проверкой
  public static List<Integer> getUniqueElementsFromStrings(List<String> list1, List<String> list2) {
    Validator.validateIntegerList(list1);
    Validator.validateIntegerList(list2);

    List<Integer> intList1 = new ArrayList<>();
    List<Integer> intList2 = new ArrayList<>();

    for (String item : list1) {
      intList1.add(Integer.parseInt(item));
    }
    for (String item : list2) {
      intList2.add(Integer.parseInt(item));
    }

    return getUniqueElements(intList1, intList2);
  }
}