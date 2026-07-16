import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public interface TaskManager {

    public ArrayList<Task> getAllTasks();

    public ArrayList<Epic> getAllEpics();

    public ArrayList<Subtask> getAllSubTasks();


    public int createNewTask(Task task);
    public int createNewEpic(Epic epic);

    public int createNewSubTask(Subtask subTask);

    public void updateTask(int id, Task task);
    public void updateEpic(int id, Epic epic);
    public void updateSubTask(int id, Subtask subTask);

    public ArrayList<Task> getPrioritizedTasks();
    public void updateEpicStatus(int id);

    public Task getTaskById(int id);

    public Epic getEpicById(int id);

    public Subtask getSubTaskById(int id);

    public ArrayList<Subtask> getSubTasksByEpicId(int id);

    public void removeTaskById(int id);

    public void removeEpicById(int id);

    public void removeSubTaskById(int id);

    public void removeAllTasks();

    public void removeAllEpics();

    public void removeAllSubTasks();

    List<Task> getHistory();
}
