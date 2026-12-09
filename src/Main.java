import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        TaskManager taskManager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        System.out.println(" ===  CLI Task Tracker Menu  ===");
        System.out.println("1. Add new task " +
                         "\n2. View all tasks" +
                         "\n3. Delete tasks" +
                         "\n4. Update description" +
                         "\n5. Update status" +
                         "\n6. List all tasks that are done" +
                         "\n7. List all tasks that are not done" +
                         "\n8. List all tasks that are in progress" +
                         "\n9. Exit"
        );
        System.out.println("==========================");

        boolean isRunning = true;
        while (isRunning) {
            System.out.print("Choose an option (from 1 to 8): ");
            int option = Integer.parseInt(sc.nextLine());

            switch(option) {

                case 1:
                    System.out.print("Add task: ");
                    String taskDescription = sc.nextLine();
                    taskManager.addNewTask(taskDescription);
                    System.out.println("Task inserted successfully.");
                    break;

                case 2:
                    try {
                        taskManager.listAllTask();
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        if (taskManager.isEmpty()) throw new IllegalStateException("List is empty.");

                        boolean deleted = false;
                        do {
                            try {
                                System.out.print("Input task id: ");
                                int taskId = Integer.parseInt(sc.nextLine());

                                taskManager.deleteTask(taskId);
                                deleted = true;
                            } catch (NoSuchElementException e) {
                                System.out.println(e.getMessage());
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid task ID. Please enter a number.");
                            }
                        } while (!deleted);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        if (taskManager.isEmpty()) throw new IllegalStateException("List is empty.");

                        boolean updated = false;
                        do {
                            try {
                                System.out.print("Input task id: ");
                                int taskId = Integer.parseInt(sc.nextLine());
                                System.out.print("Input new description: ");
                                String des = sc.nextLine();

                                taskManager.updateTaskDescription(taskId, des);
                                updated = true;
                            } catch (NoSuchElementException e) {
                                System.out.println(e.getMessage());
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid task ID. Please enter a number.");
                            } catch (IllegalStateException e) {
                                System.out.println(e.getMessage());
                                break;
                            }
                        } while (!updated);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        if (taskManager.isEmpty()) throw new IllegalStateException("List is empty.");

                        boolean updated = false;
                        do {
                            try {
                                System.out.print("Input task id: ");
                                int taskId = Integer.parseInt(sc.nextLine());
                                System.out.print("Input new status: ");
                                String status = sc.nextLine();

                                taskManager.updateTaskStatus(taskId, status);
                                updated = true;
                            } catch (NoSuchElementException e) {
                                System.out.println(e.getMessage());
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid task ID. Please enter a number.");
                            } catch (IllegalStateException e) {
                                System.out.println(e.getMessage());
                                break;
                            }
                        } while (!updated);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    try {
                        taskManager.listDoneTask();
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    System.out.println("Tasks that are not done: ");
                    System.out.printf("| %-5s | %-20s | %-15s |%n",
                            "ID", "TASK", "STATUS");
                    taskManager.listNotDoneTask();
                    break;

                case 8:
                    System.out.println("Tasks that are in progress: ");
                    System.out.printf("| %-5s | %-20s | %-15s |%n",
                            "ID", "TASK", "STATUS");
                    taskManager.listInProgressTask();
                    break;

                case 9:
                    isRunning = false;
                    break;

                default:
                    throw new IllegalArgumentException("Option is not valid.");
            }
            System.out.println("-----------------------------------");
        }

    }
}