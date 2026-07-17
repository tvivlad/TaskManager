import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileBackedTaskManager extends InMemoryTaskManager implements TaskManager{
    String fileName;
    public FileBackedTaskManager(String fileName) {
        super(new InMemoryHistoryManager());
        this.fileName = fileName;
    }
    public String toString(Task task){
        TaskTypes taskType =TaskTypes.TASK;;
        String epicId = "";
        if (task instanceof Epic) {
            taskType = TaskTypes.EPIC;
        }
        if (task instanceof Subtask) {
            taskType = TaskTypes.SUBTASK;
            epicId = Integer.toString(((Subtask) task).epicId);
        }
        return task.getId()+","+taskType.name()+","+task.name+","+task.getStatus()+","+task.getDescription()+","+task.duration+","+task.startTime+","+epicId;
    }
    public Task fromString(String value){
        String [] values = value.split(",");
        TaskTypes taskType = TaskTypes.valueOf(values[1]);
        Task task ;
        Duration _duration = null;
        LocalDateTime _startTime = null;

        if (!values[5].isEmpty()&&!values[5].equals("null")){
            _duration = Duration.parse(values[5]);
        }

        if (!values[6].isEmpty()&&!values[6].equals("null")){
            _startTime=LocalDateTime.parse(values[6]);
        }

        if (taskType == TaskTypes.TASK) {
            task = new Task(Integer.parseInt(values[0]), values[2],values[4],Status.valueOf(values[3]), _duration, _startTime);
            return task;
        }
        else if (taskType == TaskTypes.EPIC) {
            task = new Epic(Integer.parseInt(values[0]), values[2],values[4],Status.valueOf(values[3]));
            task.setId(Integer.parseInt(values[0]));
            return task;
        }
        else if (taskType == TaskTypes.SUBTASK) {
            task = new Subtask(Integer.parseInt(values[0]), values[2],values[4],Status.valueOf(values[3]), _duration, _startTime,Integer.parseInt(values[7]));
            return task;
        }else{
            throw new IllegalArgumentException("Неизвестный тип задачи:" + taskType);
        }

    }

    static String toString(HistoryManager manager){
        StringBuilder s = new StringBuilder();
        for (Task task :manager.getHistory()){
            s.append(task.getId()).append(",");
        }
        // удаляем последнюю лишнюю запятую
        if (s.length()>0){
            s.deleteCharAt(s.length()-1);
        }

        return s.toString();
    }

    static List<Integer> fromStringHistory(String value){
        List <Integer> history = new ArrayList<>();
        for (String id:value.split(",") ){
            history.add(Integer.parseInt(id));
        }
        return history;
    }

    void save() {
        try(BufferedWriter writer = Files.newBufferedWriter(Paths.get(this.fileName))) {
            for (Task task : this.tasks.values()) {
                writer.write(toString(task));
                writer.newLine();
            }
            for (Epic epic : this.epics.values()) {
                writer.write(toString(epic));
                writer.newLine();
            }
            for (Subtask subtask : this.subTasks.values()) {
                writer.write(toString(subtask));
                writer.newLine();
            }

            writer.newLine();
            if (historyManager instanceof InMemoryHistoryManager){
                if(((InMemoryHistoryManager) historyManager).getSize()!=0){
                    writer.write(toString(historyManager));
                }
            }

        }catch (IOException e){
            System.err.println(e.getMessage());
        }

    }

    static FileBackedTaskManager loadFromFile(String fileName){
        FileBackedTaskManager manager = new FileBackedTaskManager(fileName);
        try {
            List <String> lines = Files.readAllLines(Paths.get(fileName));
            boolean historyStarted = false;
            for (String line: lines){
                if (line.isEmpty()){
                    historyStarted = true;
                    continue;
                }

                if (!historyStarted){
                    Task task  = manager.fromString(line);
                    if (task!=null){
                        if (task instanceof Epic){
                            manager.epics.put(task.getId(),(Epic)task);
                        }else if (task instanceof Subtask){
                            manager.subTasks.put(task.getId(),(Subtask)task);
                        }else {
                            manager.tasks.put(task.getId(),task);
                        }
                    }


                    manager.taskCount++;
                }else{
                    String [] historyList = line.split(",");
                    for (String id: historyList) {
                        int taskId = Integer.parseInt(id);
                        Task task = manager.getTaskById(taskId);
                        if (task == null) task = manager.getEpicById(taskId);
                        if (task == null) task = manager.getSubTaskById(taskId);
                    }
                }

            }
        }catch (IOException e){
            System.err.println(e.getMessage());
        }
        return manager;
    }

    @Override
    public int createNewTask(Task task) {
        int taskId = super.createNewTask(task);
        save();
        return taskId;
    }

    @Override
    public int createNewEpic(Epic epic) {
        int epicId = super.createNewEpic(epic);
        save();
        return epicId;
    }

    @Override
    public int createNewSubTask(Subtask subTask) {
        int subTaskId = super.createNewSubTask(subTask);
        save();
        return subTaskId;
    }

    @Override
    public void updateTask(int id, Task task) {
        super.updateTask(id, task);
        save();
    }

    @Override
    public void updateEpic(int id, Epic epic) {
        super.updateEpic(id, epic);
        save();
    }

    @Override
    public void updateSubTask(int id, Subtask subTask) {
        super.updateSubTask(id, subTask);
        save();
    }

    @Override
    public void updateEpicStatus(int id) {
        super.updateEpicStatus(id);
        save();
    }

    @Override
    public void removeTaskById(int id) {
        super.removeTaskById(id);
        save();
    }

    @Override
    public void removeEpicById(int id) {
        super.removeEpicById(id);
        save();
    }

    @Override
    public void removeSubTaskById(int id) {
        super.removeSubTaskById(id);
        save();
    }

    @Override
    public void removeAllTasks() {
        super.removeAllTasks();
        save();
    }

    @Override
    public void removeAllEpics() {
        super.removeAllEpics();
        save();
    }

    @Override
    public void removeAllSubTasks() {
        super.removeAllSubTasks();
        save();
    }

    public FileBackedTaskManager(HistoryManager historyManager) {
        super(historyManager);
    }

    @Override
    public Task getTaskById(int id) {
        Task task =  super.getTaskById(id);
        save();
        return task;
    }

    @Override
    public Epic getEpicById(int id) {
        Epic epic =  super.getEpicById(id);
        save();
        return epic;
    }

    @Override
    public Subtask getSubTaskById(int id) {
        Subtask subtask =  super.getSubTaskById(id);
        save();
        return subtask;
    }

    public static void main(String[] args) {
        FileBackedTaskManager taskManager = (FileBackedTaskManager) Managers.getDefault();

        taskManager.createNewTask(new Task("first", "the first task of this manager", Status.NEW));
        taskManager.createNewTask(new Task("second", "the second task of this manager", Status.NEW));
        taskManager.createNewTask(new Task("third", "the third task of this manager", Status.NEW));
        taskManager.createNewTask(new Task("four", "the fourth task of this manager", Status.NEW));
        taskManager.createNewEpic(new Epic("first Epic", "the first epic of this manager", Status.NEW));
        taskManager.createNewEpic(new Epic("second Epic", "the second epic of this manager", Status.NEW));
        taskManager.createNewEpic(new Epic("third Epic", "the third epic of this manager", Status.NEW));
        taskManager.createNewSubTask(new Subtask("first subtask", "first subtask description for first epic!", Status.NEW, 5));
        taskManager.createNewSubTask(new Subtask("second subtask", "second subtask description for first epic!", Status.NEW, 5));
        taskManager.createNewSubTask(new Subtask("first task for second", "second subtask description for second epic!", Status.NEW, 6));
        taskManager.createNewSubTask(new Subtask("second subtask for second", "second subtask description for second epic!", Status.NEW, 6));
        taskManager.createNewTask(new Task("twelve", "the twelve task of this manager", Status.NEW));
        taskManager.createNewTask(new Task("thirteen", "the thirteen task of this manager", Status.NEW));
        taskManager.createNewTask(new Task("fourteen", "the third task of this manager", Status.NEW));

        taskManager.updateSubTask(8, new Subtask("first subtask", "first subtask description for first epic!",Status.IN_PROGRESS, 5));
        taskManager.updateSubTask(8, new Subtask("first subtask", "first subtask description for first epic!",Status.NEW, 5));
        taskManager.updateSubTask(8, new Subtask("first subtask", "first subtask description for first epic!",Status.DONE, 5));
        taskManager.updateSubTask(9, new Subtask("second subtask", "second subtask description for first epic!",Status.DONE, 5));

        taskManager.getTaskById(1);
        taskManager.getEpicById(5);
        taskManager.getTaskById(2);
        taskManager.getTaskById(3);
        taskManager.getEpicById(6);
        taskManager.getTaskById(1);
        taskManager.getTaskById(3);
        taskManager.getEpicById(5);
        taskManager.getTaskById(1);
        taskManager.getTaskById(3);
        taskManager.getEpicById(5);
        taskManager.getSubTaskById(8);
        taskManager.getSubTaskById(9);
        taskManager.getSubTaskById(10);
        taskManager.getSubTaskById(11);
        taskManager.getTaskById(12);
        taskManager.getTaskById(13);
        taskManager.getTaskById(14);
        System.out.println("История просмотров:");
        for (Task task: taskManager.getHistory()){
            System.out.println(task.id+ " : " +task.name);
        }

//        taskManager.save();

        System.out.println("Загруженные задачи!");
        FileBackedTaskManager loadedManager = FileBackedTaskManager.loadFromFile("data.csv");
        System.out.println("Загруженная история : " + FileBackedTaskManager.toString(loadedManager.historyManager));
    }



}

