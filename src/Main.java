import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = Managers.getDefault();

//        taskManager.createNewTask(new Task("first", "the first task of this manager", Status.NEW));
//        taskManager.createNewTask(new Task("second", "the second task of this manager", Status.NEW));
//        taskManager.createNewTask(new Task("third", "the third task of this manager", Status.NEW));
//        taskManager.createNewTask(new Task("four", "the fourth task of this manager", Status.NEW));
//        taskManager.createNewEpic(new Epic("first Epic", "the first epic of this manager", Status.NEW));
//        taskManager.createNewEpic(new Epic("second Epic", "the second epic of this manager", Status.NEW));
//        taskManager.createNewEpic(new Epic("third Epic", "the third epic of this manager", Status.NEW));
//        taskManager.createNewSubTask(new Subtask("first subtask", "first subtask description for first epic!", Status.NEW, 5));
//        taskManager.createNewSubTask(new Subtask("second subtask", "second subtask description for first epic!", Status.NEW, 5));
//        taskManager.createNewSubTask(new Subtask("first task for second", "second subtask description for second epic!", Status.NEW, 6));
//        taskManager.createNewSubTask(new Subtask("second subtask for second", "second subtask description for second epic!", Status.NEW, 6));
//        taskManager.createNewTask(new Task("twelve", "the twelve task of this manager", Status.NEW));
//        taskManager.createNewTask(new Task("thirteen", "the thirteen task of this manager", Status.NEW));
//        taskManager.createNewTask(new Task("fourteen", "the third task of this manager", Status.NEW));
//        for (Task task: taskManager.getAllTasks()){
//            System.out.println("task : " + task.name);
//        }
//        System.out.println("----------------------------------------------- после удаления");
//        taskManager.removeTaskById(4);
//
//        for (Task task: taskManager.getAllTasks()){
//            System.out.println("task : " + task.name);
//        }
//        System.out.println("-----------------------------------------------");
//
//        for (Task epic: taskManager.getAllEpics()){
//            System.out.println("epic : " + epic.name);
//        }
//
//        System.out.println("Задачи 1-го эпика :");
//        for (Subtask subtask: taskManager.getSubTasksByEpicId(5)){
//            System.out.println("subtask : " + subtask.name);
//        }
//
//        System.out.println("Задачи 2-го эпика :");
//        for (Subtask subtask: taskManager.getSubTasksByEpicId(6)){
//            System.out.println("subtask : " + subtask.name);
//        }
//
////        System.out.println("The task by id =1 : " + taskManager.getTaskById(1).name);
////        System.out.println("The epic by id =2 : " + taskManager.getEpicById(1).name);
//
////        System.out.println(" epic count : " + taskManager.epicCount);
//
////        System.out.println("epic 1 status : " + taskManager.epics.get(1).getStatus());
//        taskManager.updateSubTask(8, new Subtask("first subtask", "first subtask description for first epic!",Status.IN_PROGRESS, 5));
////        System.out.println("epic 1 status : " + taskManager.epics.get(1).getStatus());
//        taskManager.updateSubTask(9, new Subtask("first subtask", "first subtask description for first epic!",Status.NEW, 5));
////        System.out.println("epic 1 status : " + taskManager.epics.get(1).getStatus());
//        taskManager.updateSubTask(10, new Subtask("first subtask", "first subtask description for first epic!",Status.DONE, 5));
//        taskManager.updateSubTask(11, new Subtask("second subtask", "second subtask description for first epic!",Status.DONE, 5));
////        System.out.println("epic 1 status : " + taskManager.epics.get(1).getStatus());
//
//        taskManager.getTaskById(1);
//        taskManager.getEpicById(5);
//        taskManager.getTaskById(2);
//        taskManager.getTaskById(3);
//        taskManager.getEpicById(6);
//        taskManager.getTaskById(1);
//        taskManager.getTaskById(3);
//        taskManager.getEpicById(5);
//        taskManager.getTaskById(1);
//        taskManager.getTaskById(3);
//        taskManager.getEpicById(5);
//        taskManager.getSubTaskById(8);
//        taskManager.getSubTaskById(9);
//        taskManager.getSubTaskById(10);
//        taskManager.getSubTaskById(11);
//        taskManager.getTaskById(12);
//        taskManager.getTaskById(13);
//        taskManager.getTaskById(14);
//        System.out.println("История просмотров:");
//        for (Task task: taskManager.getHistory()){
//            System.out.println(task.id+ " : " +task.name);
//        }

        LocalDateTime initialTime = LocalDateTime.now();
        taskManager.createNewTask(new Task(1, "first", "the first task of this manager", Status.NEW, Duration.ofHours(2), initialTime));
        taskManager.createNewTask(new Task(2, "second", "the second task of this manager", Status.NEW, Duration.ofHours(1), initialTime.plusHours(2)));
        taskManager.createNewTask(new Task(3, "third", "the third task of this manager", Status.NEW, Duration.ofHours(1), initialTime.plusHours(7)));
        taskManager.createNewTask(new Task(4, "four", "the fourth task of this manager", Status.NEW, Duration.ofHours(1), initialTime.plusHours(5)));
        taskManager.createNewEpic(new Epic(5, "first Epic", "the first epic of this manager", Status.NEW));
        taskManager.createNewEpic(new Epic(6, "second Epic", "the second epic of this manager", Status.NEW));
        taskManager.createNewEpic(new Epic(7, "third Epic", "the third epic of this manager", Status.NEW));
        taskManager.createNewSubTask(new Subtask(8, "first subtask", "first subtask description for first epic!", Status.NEW, Duration.ofHours(1), initialTime.plusHours(11), 5));
        taskManager.createNewSubTask(new Subtask(9, "second subtask", "second subtask description for first epic!", Status.NEW, Duration.ofHours(1), initialTime.plusHours(9), 5));

        ArrayList<Task> sortedTasks = taskManager.getPrioritizedTasks();
        for (Task task : sortedTasks){
            System.out.println(task.getId()+" - "+" time: "+task.startTime+ " - " + task.getEndTime()+" duration: "+ task.duration+ " :: "+task.getName()+" : "+task.getDescription());
        }
    }
}
