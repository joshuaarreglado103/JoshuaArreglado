import java.util.LinkedList;

public class LinkedListTasks {

    private static LinkedList<String> tasks = new LinkedList();

    public static void add(String task) {
        tasks.add(task);
    }

    public static void remove(int index) {
        tasks.remove(index);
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
