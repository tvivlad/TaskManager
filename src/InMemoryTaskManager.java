import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class InMemoryTaskManager implements TaskManager{
   HashMap<Integer, Task> tasks = new HashMap<>();
   HashMap <Integer, Epic> epics = new HashMap<>();
   HashMap <Integer, Subtask> subTasks = new HashMap<>();

    int taskCount;
//    int epicCount;
//    int subTasksCount;

    HistoryManager historyManager;

    public InMemoryTaskManager(HistoryManager historyManager) {
        taskCount = 0;
        this.historyManager = historyManager;
    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return new ArrayList <>(tasks.values());
    }
    @Override
    public ArrayList<Epic> getAllEpics() {
        return new ArrayList <>(epics.values());
    }
    @Override
    public ArrayList<Subtask> getAllSubTasks() {
        return new ArrayList <>(subTasks.values());
    }

    @Override
    public void createNewTask(Task task){
        this.taskCount++;
        task.setId(this.taskCount);
        this.tasks.put(this.taskCount, task);
    }
    @Override
    public void createNewEpic(Epic epic){
        this.taskCount++;
        epic.setId(this.taskCount);
        this.epics.put(this.taskCount, epic);

    }
    @Override
    public void createNewSubTask(Subtask subTask){
        this.taskCount++;
        subTask.setId(this.taskCount);
        System.out.println("subtask id: " + subTask.getId());
        System.out.println("subtask epic id : " + subTask.epicId);
        this.epics.get(subTask.epicId).addSubtask(subTask.getId());
        this.subTasks.put(subTask.getId(), subTask);
        this.updateEpicStatus(subTask.epicId);
    }
    @Override
    public void updateTask(int id, Task task){
        this.tasks.put(task.getId(), task);
    }
    @Override
    public void updateEpic(int id, Epic epic){
        this.epics.put(epic.getId(), epic);
    }
    @Override
    public void updateSubTask(int id, Subtask subTask){
        this.subTasks.put(subTask.getId(), subTask);
        this.updateEpicStatus(subTask.epicId);
    }

    @Override
    public void updateEpicStatus(int id){
        int newCount = 0;
        int doneCount = 0;

        for (int subId : this.epics.get(id).epicSubtasks){
            if (this.subTasks.get(subId).getStatus()==Status.NEW){
                newCount++;
            }
            if (this.subTasks.get(subId).getStatus()==Status.DONE){
                doneCount++;
            }

        }
        this.epics.get(id).status = Status.IN_PROGRESS;

        if (this.epics.get(id).epicSubtasks.size() == newCount){
            this.epics.get(id).status= Status.NEW;
        }

        if (this.epics.get(id).epicSubtasks.size() == doneCount){
            this.epics.get(id).status= Status.DONE;
        }
    }
    @Override
    public Task getTaskById(int id){
        Task task = this.tasks.get(id);
        if (task !=null){
            this.historyManager.add(task);
        }
        return task;
    }
    @Override
    public Epic getEpicById(int id){
        Epic epic = this.epics.get(id);
        if(epic != null){
            this.historyManager.add(epic);
        }

        return epic;
    }
    @Override
    public Subtask getSubTaskById(int id){
        Subtask subtask = this.subTasks.get(id);
        if(subtask != null){
            this.historyManager.add(subtask);
        }

        return subtask;
    }
    @Override
    public ArrayList<Subtask> getSubTasksByEpicId(int id){
        ArrayList<Subtask> subs= new ArrayList<>();
        for (int subId : this.epics.get(id).epicSubtasks){
            subs.add(this.subTasks.get(subId));
        }
        return subs;
    }
    @Override
    public void removeTaskById(int id){
        this.tasks.remove(id);
    }
    @Override
    public void removeEpicById(int id){
        this.epics.remove(id);
    }
    @Override
    public void removeSubTaskById(int id){
        this.subTasks.remove(id);
    }
    @Override
    public void removeAllTasks() {
        this.tasks.clear();
    }
    @Override
    public void removeAllEpics() {
        this.epics.clear();
    }
    @Override
    public void removeAllSubTasks() {
        this.subTasks.clear();
    }

    @Override
    public List<Task> getHistory() {
        return historyManager.getHistory();
    }
}
