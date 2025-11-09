import java.util.*;
import java.io.*;

public class SchoolAnalysis {
  private List<Student> students;

  public SchoolAnalysis() {
    this.students = new ArrayList<>();
  }

  public void addStudent(Student student) {
    students.add(student);
  }

  public int getStudentCount() {
    return students.size();
  }

  public void loadFromFile(String filename) throws IOException {
    students.clear();
    BufferedReader reader = new BufferedReader(new FileReader(filename));
    String line;

    while ((line = reader.readLine()) != null) {
      try {
        String[] parts = line.split(" ");
        if (parts.length == 4) {
          String lastName = parts[0];
          String firstName = parts[1];
          int school = Integer.parseInt(parts[2]);
          int score = Integer.parseInt(parts[3]);

          Validator.validateStudentData(lastName, firstName, school, score);
          students.add(new Student(lastName, firstName, school, score));
        }
      } catch (Exception e) {
        System.out.println("Ошибка в строке: " + line + " - " + e.getMessage());
      }
    }
    reader.close();
  }

  public Set<Integer> findSchoolsAboveAverage() {
    if (students.size() < 5) {
      throw new IllegalStateException("Нужно минимум 5 учеников! Сейчас: " + students.size());
    }

    double districtAverage = 0;
    for (Student student : students) {
      districtAverage += student.getScore();
    }
    districtAverage /= students.size();

    Map<Integer, Double> schoolAverages = new HashMap<>();
    Map<Integer, Integer> schoolCounts = new HashMap<>();

    for (Student student : students) {
      int school = student.getSchool();
      int score = student.getScore();

      if (!schoolAverages.containsKey(school)) {
        schoolAverages.put(school, 0.0);
        schoolCounts.put(school, 0);
      }
      schoolAverages.put(school, schoolAverages.get(school) + score);
      schoolCounts.put(school, schoolCounts.get(school) + 1);
    }

    for (int school : schoolAverages.keySet()) {
      double average = schoolAverages.get(school) / schoolCounts.get(school);
      schoolAverages.put(school, average);
    }

    Set<Integer> result = new TreeSet<>();
    for (int school : schoolAverages.keySet()) {
      if (schoolAverages.get(school) > districtAverage) {
        result.add(school);
      }
    }

    return result;
  }
}