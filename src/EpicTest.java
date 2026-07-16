import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EpicTest {
    private static TaskManager taskManager;
    @BeforeAll
    public static void initApp(){
        taskManager = Managers.getDefault();
    }

    @Test
    public void emptyListOfSubTasks() {
        System.out.println("Проверяем случай когда список подзадач пуст");
        Epic emptyEpic = new Epic("EmptyEpic", "Test epic description", Status.NEW);
        taskManager.createNewEpic(emptyEpic);

        Assertions.assertEquals(Status.NEW, emptyEpic.status, "Не верный статус при пустом списке подзадач!!!");
    }


    @Test
    public void allSubtaskNew(){
        System.out.println("Проверяем случай, когда все подзадачи NEW");
        Epic allNewEpic = new Epic("AllNew", "Test epic with all new Subtasks", Status.NEW);
        taskManager.createNewEpic(allNewEpic);
        taskManager.createNewSubTask(new Subtask("Subtask1", "all new subtask1", Status.NEW, allNewEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask2", "all new subtask2", Status.NEW, allNewEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask3", "all new subtask3", Status.NEW, allNewEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask4", "all new subtask4", Status.NEW, allNewEpic.getId()));
        Assertions.assertEquals(Status.NEW, allNewEpic.status, "Не верный статус при всех подзадачаx со статусом NEW");
    }

    @Test
    public void allSubtaskDone(){
        System.out.println("Проверяем случай, когда все подзадачи Done");
        Epic allDoneEpic = new Epic("AllDone", "Test epic with all Done Subtasks", Status.NEW);
        taskManager.createNewEpic(allDoneEpic);
        taskManager.createNewSubTask(new Subtask("Subtask1", "all Done subtask1", Status.DONE, allDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask2", "all Done subtask2", Status.DONE, allDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask3", "all Done subtask3", Status.DONE, allDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask4", "all Done subtask4", Status.DONE, allDoneEpic.getId()));
        Assertions.assertEquals(Status.DONE, allDoneEpic.status, "Не верный статус при всех подзадачаx со статусом Done");
    }

    @Test
    public void allSubtaskNewDone(){
        System.out.println("Проверяем случай, когда есть задачи Done и New");
        Epic allNewAndDoneEpic = new Epic("AllNewDone", "Test epic with all new and Done Subtasks", Status.NEW);
        taskManager.createNewEpic(allNewAndDoneEpic);
        taskManager.createNewSubTask(new Subtask("Subtask1", "all new subtask1", Status.NEW, allNewAndDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask2", "all new subtask2", Status.NEW, allNewAndDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask3", "all Done subtask3", Status.DONE, allNewAndDoneEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask4", "all Done subtask4", Status.DONE, allNewAndDoneEpic.getId()));
        Assertions.assertEquals(Status.IN_PROGRESS, allNewAndDoneEpic.status, "Не верный статус при всех подзадачаx со статусоми New и Done");
    }

    @Test
    public void allSubtaskInProgress(){
        System.out.println("Проверяем случай, когда все подзадачи IN_PROGRESS");
        Epic allInProgressEpic = new Epic("AllInProgress", "Test epic with all Done Subtasks", Status.NEW);
        taskManager.createNewEpic(allInProgressEpic);
        taskManager.createNewSubTask(new Subtask("Subtask1", "all InProgress subtask1", Status.IN_PROGRESS, allInProgressEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask2", "all InProgress subtask2", Status.IN_PROGRESS, allInProgressEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask3", "all InProgress subtask3", Status.IN_PROGRESS, allInProgressEpic.getId()));
        taskManager.createNewSubTask(new Subtask("Subtask4", "all InProgress subtask4", Status.IN_PROGRESS, allInProgressEpic.getId()));
        Assertions.assertEquals(Status.IN_PROGRESS, allInProgressEpic.status, "Не верный статус при всех подзадачаx со статусом IN_PROGRESS");
    }


}