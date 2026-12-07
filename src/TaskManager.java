import java.util.ArrayList;
import java.util.NoSuchElementException;

public class TaskManager {
    ArrayList<Task> list = new ArrayList<>();

    public boolean isEmpty() { return list.isEmpty(); }

    // helper method
    public Task findById(int id) {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        for (Task task : list) {
            if (task.getId() == id) {
                return task;
            }
        }
        throw new NoSuchElementException("Task is not found. Please try again.");
    }

    // Case 1
    public void addNewTask(String description) {
        Task newTask = new Task(description);
        list.add(newTask);
    }

    // Case 2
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

    // Case 3
    public void deleteTask(int id) {
        Task task = findById(id);
        list.remove(task);
        System.out.println("Task deleted successfully.");
    }

    // Case 4
    public void updateTaskDescription(int id, String description) {
        Task task = findById(id);
        if (task.getId() == id) {
            task.updateDescription(description);
            System.out.println("Description changed successfully.");
        }
    }

    public void updateTaskStatus(int id, String status) {
        Task task = findById(id);
        if (task.getId() == id) {
            if (status.equalsIgnoreCase("DONE")) {
                task.markDone();
            } else if (status.equalsIgnoreCase("IN_PROGRESS")) {
                task.markInProgress();
            }
            System.out.println("Status changed successfully.");
        }
    }

    public void listDoneTask() {
        for (int i=0; i < list.size(); i++) {
            if (!list.get(i).getStatus().equals(Status.DONE)) {
                throw new IllegalStateException("No done task are found.");
            }
            System.out.println(list.get(i));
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