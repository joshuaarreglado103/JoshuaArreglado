import java.util.ArrayList;

public class ArrayListTasks {

    private static ArrayList<String> tasks = new ArrayList();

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
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    public static int size() {
        return tasks.size();
    }
}

