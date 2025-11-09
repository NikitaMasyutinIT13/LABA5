import java.util.*;

public class Polyline {
  private List<Point> points;

  public Polyline(List<Point> points) {
    this.points = new ArrayList<>(points);
  }

  public List<Point> getPoints() {
    return points;
  }
  @Override
  public String toString() {
    return "Линия " + points;
  }
}