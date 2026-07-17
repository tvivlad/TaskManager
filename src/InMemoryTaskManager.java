import java.time.LocalDateTime;
import java.util.*;
import java.time.Duration;

public class InMemoryTaskManager implements TaskManager{
   HashMap<Integer, Task> tasks = new HashMap<>();
   HashMap <Integer, Epic> epics = new HashMap<>();
   HashMap <Integer, Subtask> subTasks = new HashMap<>();
// Сортировка без учета Nulls написанная с помощью лямбда выражений
//   TreeSet<Task> sortedTasks= new TreeSet<>((t1, t2)-> {
//       int timeCompare = t1.startTime.compareTo(t2.startTime);
//       if (timeCompare != 0) {
//           return timeCompare;
//       }
//       // Если время совпадает, сравниваем по ID (предполагается, что у Task есть метод getId())
//       return Integer.compare(t1.getId(), t2.getId());
//   });

    // Сортировка с помощью цепочки вызовов fluentAPI интерфейса Comparator

    Comparator<Task> comparator = Comparator
            .comparing((Task t) -> t.startTime, Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparingInt(Task::getId);

    TreeSet<Task> sortedTasks= new TreeSet<>(comparatorgit );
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

    public ArrayList<Task> getPrioritizedTasks(){
        sortedTasks.clear();
        sortedTasks.addAll(tasks.values());
        sortedTasks.addAll(subTasks.values());

        return new ArrayList <>(sortedTasks);
    }

    @Override
    public int createNewTask(Task task){
        this.taskCount++;
        task.setId(this.taskCount);
        this.tasks.put(this.taskCount, task);
        return task.getId();
    }
    @Override
    public int createNewEpic(Epic epic){
        this.taskCount++;
        epic.setId(this.taskCount);
        this.epics.put(this.taskCount, epic);
        return epic.getId();
    }
    @Override
    public int createNewSubTask(Subtask subTask){
        this.taskCount++;
        subTask.setId(this.taskCount);
        System.out.println("subtask id: " + subTask.getId());
        System.out.println("subtask epic id : " + subTask.epicId);
        if (this.epics.containsKey(subTask.epicId)){
            this.epics.get(subTask.epicId).addSubtask(subTask.getId());
            this.subTasks.put(subTask.getId(), subTask);
            this.updateEpicStatus(subTask.epicId);
            return subTask.getId();
        }else {
            throw new IllegalArgumentException();
        }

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
        if (subTasks.containsKey(id)){
            this.subTasks.put(subTask.getId(), subTask);
            this.updateEpicStatus(subTask.epicId);
        }else{
            throw new IllegalArgumentException();
        }

    }

    @Override
    public void updateEpicStatus(int id){
        int newCount = 0;
        int doneCount = 0;

        LocalDateTime earliestStart = null;
        LocalDateTime latestEnd = null;
        Epic epic = this.epics.get(id);
        int totalSubtasks = epic.epicSubtasks.size();
        for (int subId : epic.epicSubtasks){
            Subtask subtask = this.subTasks.get(subId);

            if (subtask.getStatus()==Status.NEW){
                newCount++;
            }
            if (subtask.getStatus()==Status.DONE){
                doneCount++;
            }

            if (earliestStart == null || subtask.startTime == null){
                continue;
            }

            if (earliestStart== null || subtask.startTime.isBefore(earliestStart)){
                earliestStart = subtask.startTime;

            }
            if (latestEnd == null || subtask.getEndTime().isAfter(latestEnd)){
                latestEnd = subtask.getEndTime();
            }
        }



        if (totalSubtasks>0 && epic.epicSubtasks.size() == newCount){
            epic.status= Status.NEW;
        }else if (totalSubtasks>0 && epic.epicSubtasks.size() == doneCount){
            epic.status= Status.DONE;
        }else
            epic.status = Status.IN_PROGRESS;

        if (earliestStart != null){
            epic.startTime = earliestStart;
            if(latestEnd !=null){
                epic.endTime = latestEnd;
                epic.setDuration(Duration.between(earliestStart, latestEnd));
            }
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
