import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private int id;
    private String description;
    private Status status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private static int lastAddId = 0;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Task(String description) {
        this.id = ++lastAddId;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public int getId()                    { return id; }
    public String getDescription()        { return description; }
    public Status getStatus()             { return status; }
    public String getCreateTime()         { return createdAt.format(formatter); }
    public String getUpdateTime()         { return updatedAt.format(formatter); }

    public void updateDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public void setNewStatus(Status newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    public void markInProgress() {
        this.status = Status.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    public void markDone() {
        this.status = Status.DONE;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format(
                "| %-5d | %-17s | %-13s | %-18s | %-18s |",
                id, description, status, getCreateTime(), getUpdateTime()
        );
    }

}
