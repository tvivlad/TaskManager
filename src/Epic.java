import java.time.LocalDateTime;
import java.util.ArrayList;

public class Epic extends Task {
    ArrayList<Integer> epicSubtasks = new ArrayList<Integer>();
    LocalDateTime endTime;
    public Epic(String name, String description, Status status) {
        super(name, description, status);
    }

    public Epic(int id, String name, String description, Status status) {
        super(id, name, description, status);
    }

    public ArrayList<Integer> getSubtasks() {
        return epicSubtasks;
    }

    public void addSubtask(int subtaskId) {
        this.epicSubtasks.add(subtaskId);
    }

    @Override
    public LocalDateTime getEndTime(){
        return endTime;
    }
}
