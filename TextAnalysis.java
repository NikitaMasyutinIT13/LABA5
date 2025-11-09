import java.util.*;

public class TextAnalysis {
  public static Set<Character> findUniqueCharacters(String text) {
    String[] words = text.split("\\s+");
    Map<Character, Set<String>> charToWords = new HashMap<>();

    for (String word : words) {
      Set<Character> uniqueCharsInWord = new HashSet<>();
      for (char c : word.toCharArray()) {
        if (Character.isLetter(c)) {
          uniqueCharsInWord.add(c);
        }
      }

      for (char c : uniqueCharsInWord) {
        if (!charToWords.containsKey(c)) {
          charToWords.put(c, new HashSet<>());
        }
        charToWords.get(c).add(word);
      }
    }

    Set<Character> result = new HashSet<>();
    for (char c : charToWords.keySet()) {
      if (charToWords.get(c).size() == 1) {
        result.add(c);
      }
    }

    return result;
  }
}