import java.util.*;

public class QueueOperations {
  public static <T> Queue<T> reverseQueue(Queue<T> queue) {
    Stack<T> stack = new Stack<>();
    Queue<T> reversedQueue = new LinkedList<>();

    while (!queue.isEmpty()) {
      stack.push(queue.poll());
    }

    while (!stack.isEmpty()) {
      reversedQueue.offer(stack.pop());
    }

    return reversedQueue;
  }
}