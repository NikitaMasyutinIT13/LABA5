import java.util.List;

public class MeowService {

  public static void makeAllMeow(List<Meowable> meowableObjects, int meowCount) {
    for (Meowable meowable : meowableObjects) {
      for (int i = 0; i < meowCount; i++) {
        meowable.meow();
      }
    }
    System.out.println("Мяуканье завершено!");
  }

  public static void makeAllMeow(List<Meowable> meowableObjects) {
    makeAllMeow(meowableObjects, 1);
  }
}