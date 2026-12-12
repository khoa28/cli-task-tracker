import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class TaskManager {
    ArrayList<Task> list = new ArrayList<>();

    public boolean isEmpty() { return list.isEmpty(); }
    private void printHeader() {
        System.out.printf("| %-5s | %-17s | %-13s | %-18s | %-18s |%n",
                "ID", "       TASK", "    STATUS", "     Created at", "     Updated at");
    }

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

    public boolean isTaskFound(int id) {
        for (Task task : list) {
            if (task.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // Case 1
    public void addNewTask(String description) {
        Task newTask = new Task(description);
        list.add(newTask);
    }

    // Case 2
    public void listAllTask() {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        printHeader();
        for (Task task : list) {
            System.out.println(task);
        }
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

    // Case 5
    public void updateTaskStatus(int id, String newStatus) {
        Task task = findById(id);

        // throw IllegalArgumentException if input wrong type of Status
        Status status = Status.valueOf(newStatus.trim().toUpperCase());
        task.setNewStatus(status);

        System.out.println("Status changed successfully.");
    }

    // Case 6,7,8
    public void listByStatus(Status status, String title) {
        if (list.isEmpty()) throw new IllegalStateException("List is empty.");
        List<Task> filtered = new ArrayList<>();
        for (Task task : list) {
            if (task.getStatus() == status) {
                filtered.add(task);
            }
        }
        if (filtered.isEmpty()) throw new NoSuchElementException("There are no tasks with " + status + " status.");
        System.out.println(title);
        printHeader();
        for (Task task : filtered) {
            System.out.println(task);
        }
    }

}