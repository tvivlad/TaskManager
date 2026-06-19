import java.util.ArrayList;

public class Epic extends Task {
    ArrayList<Integer> epicSubtasks = new ArrayList<Integer>();
    public Epic(String name, String description, Status status) {
        super(name, description, status);
    }

    public ArrayList<Integer> getSubtasks() {
        return epicSubtasks;
    }

    public void addSubtask(int subtaskId) {
        this.epicSubtasks.add(subtaskId);
    }

}
