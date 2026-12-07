import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private int id;
    private String description;
    private Status status;
    private LocalDateTime createdAt, updatedAt;
    private static int lastAddId = 0;

    public Task(String description) {
        this.id = ++lastAddId;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getId()                    { return id; }
    public String getDescription()        { return description; }
    public Status getStatus()             { return status; }
    public LocalDateTime getCreateTime()  { return LocalDateTime.now(); }
    public LocalDateTime getUpdateTime()  { return LocalDateTime.now(); }

    public void updateDescription(String description) {
        this.description = description;
        //this.updatedAt = LocalDateTime.now();
    }

    public void markInProgress() {
        this.status = Status.IN_PROGRESS;
        //this.updatedAt = LocalDateTime.now();
    }

    public void markDone() {
        this.status = Status.DONE;
        //this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format(
                "| %-5d | %-20s | %-10s |",
                id, description, status
        );
    }

}
