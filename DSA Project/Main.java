import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nTO-DO LIST MENU");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Display Tasks");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear input

            // ADD TASK
            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = sc.nextLine();

                ArrayListTasks.add(task);
                LinkedListTasks.add(task);
                QueueTasks.add(task);

                System.out.println("Task added.");
            }

            // REMOVE TASK
            else if (choice == 2) {
                if (ArrayListTasks.size() == 0) {
                    System.out.println("No tasks to remove.");
                    continue;
                }

                ArrayListTasks.display();
                System.out.print("Enter task number to remove: ");
                int index = sc.nextInt() - 1;

                if (index < 0 || index >= ArrayListTasks.size()) {
                    System.out.println("Invalid task number.");
                    continue;
                }

                ArrayListTasks.remove(index);
                LinkedListTasks.remove(index);
                QueueTasks.remove(index);

                System.out.println("Task removed.");
            }

            // DISPLAY TASKS
            else if (choice == 3) {
                System.out.println("\nTasks:");
                ArrayListTasks.display();
            }

            else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
    