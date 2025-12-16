import java.util.LinkedList;
import java.util.Queue;

public class QueueTasks {

    private static Queue<String> tasks = new LinkedList<>();

    public static void add(String task) {
        tasks.add(task);
    }

    public static void remove(int index) {
        Queue<String> newQueue = new LinkedList<>();
        int i = 0;

        for (String task : tasks) {
            if (i != index) {
                newQueue.add(task);
            }
            i++;
        }

        tasks = newQueue;
    }

    public static void display() {
        if (tasks.size() == 0) {
            System.out.println("No tasks.");
        } else {
            int i = 1;
            for (String task : tasks) {
                System.out.println(i + ". " + task);
                i++;
            }
        }
    }
}