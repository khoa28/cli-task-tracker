import java.util.ArrayList;
import java.util.NoSuchElementException;

public class TaskManager {
    ArrayList<Task> list = new ArrayList<>();

    public void addNewTask(String description) {
        Task newTask = new Task(description);
        list.add(newTask);
    }

    public void listAllTask() {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        System.out.printf("| %-5s | %-20s | %-10s |%n",
                "ID", "       TASK", "STATUS");
        for (Task task : list) {
            System.out.println(task);
        }
    }

    public void deleteTask(int taskId) {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        for (int i=0; i < list.size(); i++) {
            if (list.get(i).getId() == taskId) {
                list.remove(i);
                System.out.println("Task deleted successfully.");
                return;
            }
        }
        throw new NoSuchElementException("Task not found. Please try again.");
    }

    public void listDoneTask() {
        for (Task task : list) {
            if (!task.getStatus().equals(Status.DONE)) {
                throw new IllegalStateException("No done task are found.");
            }
            System.out.println(task);
        }
    }

    public void listInProgressTask() {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        System.out.println("Tasks that are in progress: ");
        for (Task task : list) {
            if (task.getStatus().equals(Status.IN_PROGRESS)) {
                System.out.println(task);
            }
        }
    }

    public void listNotDoneTask() {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        System.out.println("Tasks that are not done: ");
        for (Task task : list) {
            if (task.getStatus().equals(Status.TODO)) {
                System.out.println(task);
            }
        }
    }



}
