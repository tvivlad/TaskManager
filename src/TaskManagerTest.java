import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public abstract class TaskManagerTest <T extends TaskManager>{
    T manager;

    @BeforeEach
    public abstract void initManager();

    // Тесты на проверку совпадения id эпика у подзадач и у самого эпика (по ТЗ)
    @Test
    public void testSubTaskHasEpic(){
        Epic epic = new Epic("Test Epic", "Test Epic Description", Status.NEW);
        Subtask subtask1 = new Subtask("Subtask1", "Subtask1 description",Status.NEW,epic.getId());

        assertEquals(epic.getId(), subtask1.epicId);
    }

    // Тесты на проверку обновления статуса эпика (по ТЗ)
    @Test
    public void testEpicUpdateStatus(){
        Epic epic = new Epic("Test Epic", "Test Epic Description", Status.NEW);
        manager.createNewEpic(epic);
        Subtask subtask1 = new Subtask("Subtask1", "Subtask1 description",Status.NEW,epic.getId());
        Subtask subtask2 = new Subtask("Subtask2", "Subtask2 description",Status.IN_PROGRESS,epic.getId());
        manager.createNewSubTask(subtask1);
        manager.createNewSubTask(subtask2);

        assertEquals(Status.IN_PROGRESS, epic.getStatus(), "Статус эпика должен быть IN_PROGRESS");
    }
    @Test
    public void testCreateNewTask(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);

        Task savedTask = manager.getTaskById(taskId);
        assertNotNull(savedTask, "Объект не должен быть пустым");
        assertEquals(task, savedTask, "Задачи не совпадают");
    }

    @Test
    public void testUpdateTask(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);
        Task updatedTask = new Task("UpdatedTask", "UpdatedTask description", Status.NEW);
        manager.updateTask(taskId, updatedTask);
        Task updatedAndSavedTask = manager.getTaskById(taskId);

        assertNotNull(updatedAndSavedTask, "Объект не должен быть пустым");
        assertEquals("UpdatedTask", updatedAndSavedTask.name, "Имена задач не совпадают");
        assertEquals("UpdatedTask description", updatedAndSavedTask.name, "Описания задач не совпадают");
        assertEquals(Status.NEW, updatedAndSavedTask.status, "Статусы задач не совпадают");
    }

    @Test
    public void testUpdateTaskWithEmptyList(){
        Task updatedTask = new Task("UpdatedTask", "UpdatedTask description", Status.NEW);
        manager.updateTask(1, updatedTask);
        Task updatedAndSavedTask = manager.getTaskById(1);

        assertNull(updatedAndSavedTask, "Объект должен быть пустым");
    }

    @Test
    public void testUpdateTaskWithWrongId(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);

        Task updatedTask = new Task("UpdatedTask", "UpdatedTask description", Status.NEW);
        manager.updateTask(taskId+1, updatedTask);
        Task updatedAndSavedTask = manager.getTaskById(taskId+1);

        assertNull(updatedAndSavedTask, "Объект должен быть пустым");
    }


    @Test
    public void testGetTaskByIdWithEmptyList(){
        Task savedTask = manager.getTaskById(1);
        assertNull(savedTask, "Объект должен быть пустым");
    }

    @Test
    public void testGetTaskByIdWithWrongId(){
        Task task = new Task("SubTask", "SubTask1 description",Status.NEW);
        manager.createNewTask(task);
        Task savedTask = manager.getTaskById(2);
        assertNull(savedTask, "Объект должен быть пустым");
    }

    @Test
    public void testRemoveTask(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);
        manager.removeTaskById(taskId);

        Task removedTask = manager.getTaskById(taskId);
        assertNull(removedTask, "Объект должен быть пустым");

    }

    @Test
    public void testRemoveTaskByIdWithEmptyList(){
        assertDoesNotThrow(()->manager.removeTaskById(1), "Удаление задачи из пустого списка недолжно выбрасывать исключение");
    }

    @Test
    public void testRemoveTaskByIdWithWrongId(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);

        assertDoesNotThrow(()->manager.removeTaskById(taskId+1), "Удаление задачи с несуществующим id выбрасывать исключение");
    }


    // Тесты для Эпиков
    @Test
    public void testCreateNewEpic(){
        Epic epic = new Epic("Epic", "Epic1 description",Status.NEW);
        int epicId = manager.createNewEpic(epic);

        Task savedEpic = manager.getEpicById(epicId);
        assertNotNull(savedEpic, "Объект не должен быть пустым");
        assertEquals(epic, savedEpic, "Задачи не совпадают");
    }
    @Test
    public void testUpdateEpicWithWrongId(){
        Epic epic = new Epic("Task", "Task1 description",Status.NEW);
        int epicId = manager.createNewEpic(epic);

        Epic updatedEpic = new Epic("UpdatedEpic", "UpdatedEpic description", Status.NEW);
        manager.updateEpic(epicId+1, updatedEpic);
        Epic updatedAndSavedEpic = manager.getEpicById(epicId+1);
        assertNull(updatedAndSavedEpic, "Объект должен быть пустым");
    }

    @Test
    public void testGetEpicByIdWithEmptyList(){
        Task savedEpic = manager.getEpicById(1);
        assertNull(savedEpic, "Объект должен быть пустым");
    }

    @Test
    public void testGetEpicByIdWithWrongId(){
        Epic epic = new Epic("Epic", "Epic description",Status.NEW);
        manager.createNewEpic(epic);
        Task savedEpic = manager.getEpicById(2);
        assertNull(savedEpic, "Объект должен быть пустым");
    }

    @Test
    public void testRemoveEpic(){
        Epic epic = new Epic("Epic", "Epic description",Status.NEW);
        int epicId = manager.createNewEpic(epic);
        manager.removeEpicById(epicId);

        Epic removedEpic = manager.getEpicById(epicId);
        assertNull(removedEpic, "Объект должен быть пустым");

    }

    @Test
    public void testRemoveEpicByIdWithEmptyList(){
        assertDoesNotThrow(()->manager.removeEpicById(1), "Удаление эпика из пустого списка недолжно выбрасывать исключение");
    }

    @Test
    public void testRemoveEpicByIdWithWrongId(){
        Epic epic = new Epic("Epic", "Epic description",Status.NEW);
        int epicId = manager.createNewEpic(epic);

        assertDoesNotThrow(()->manager.removeEpicById(epicId+1), "Удаление эпика с несуществующим id выбрасывать исключение");
    }


    // Тесты для подзадач
    @Test
    public void testCreateNewSubtask(){
        Epic epic = new Epic("Epic", "Epic description ", Status.NEW);
        int epicId = manager.createNewEpic(epic);
        Subtask subTask = new Subtask("Subtask", "SubTask1 description",Status.NEW, epicId);
        int subTaskId = manager.createNewSubTask(subTask);

        Task savedSubtask = manager.getSubTaskById(subTaskId);
        assertNotNull(savedSubtask, "Объект не должен быть пустым");
        assertEquals(subTask, savedSubtask, "Задачи не совпадают");
    }

    @Test
    public void testCreateNewSubtaskWithWrongEpicId(){
        Epic epic = new Epic("Epic", "Epic description ", Status.NEW);
        int epicId = manager.createNewEpic(epic);
        assertThrows(IllegalArgumentException.class,
                ()->manager.createNewSubTask(new Subtask("Subtask", "SubTask1 description",Status.NEW, epicId+1)),
                "При создании подзадачи с несуществующим эпиком должно выбрасываться ислключение IllegalArgumentException");
    }

    @Test
    public void testUpdateSubtask(){
        Epic epic = new Epic("Epic", "Epic description ", Status.NEW);
        int epicId = manager.createNewEpic(epic);

        Subtask subTask = new Subtask("Subtask", "Subtask description",Status.NEW, epicId);
        int taskId = manager.createNewSubTask(subTask);

        Subtask updatedSubtask = new Subtask("UpdatedSubtask", "UpdatedSubtask description", Status.NEW, epicId+1);
        manager.updateSubTask(taskId+1, updatedSubtask);
        Subtask updatedAndSavedSubtask = manager.getSubTaskById(taskId+1);

        assertNull(updatedAndSavedSubtask, "Объект должен быть пустым");
    }

    @Test
    public void testUpdateSubtaskWithWrongId(){
        Epic epic = new Epic("Epic", "Epic description ", Status.NEW);
        int epicId = manager.createNewEpic(epic);

        Subtask subTask = new Subtask("Subtask", "Subtask description",Status.NEW, epicId);
        int taskId = manager.createNewSubTask(subTask);

        Subtask updatedSubtask = new Subtask("UpdatedSubtask", "UpdatedSubtask description", Status.NEW, epicId+1);
        manager.updateSubTask(taskId+1, updatedSubtask);
        Subtask updatedAndSavedSubtask = manager.getSubTaskById(taskId+1);

        assertNull(updatedAndSavedSubtask, "Объект должен быть пустым");
    }

    @Test
    public void testUpdateSubtaskWithEmptySubTaskList(){
        Subtask updatedSubtask = new Subtask("UpdatedSubtask", "UpdatedSubtask description", Status.NEW, 1);
        assertThrows(IllegalArgumentException.class,
                ()->manager.updateSubTask(1, updatedSubtask),
                "При обновлении подзадачи с пустым списком подзадач должно выбрасываться ислключение IllegalArgumentException");
    }


    @Test
    public void testGetSubtaskByIdWithEmptyList(){
        Subtask savedSubtask = manager.getSubTaskById(1);
        assertNull(savedSubtask, "Объект должен быть пустым");
    }

    @Test
    public void testGetSubtaskByIdWithWrongId(){
        Epic epic = new Epic("Epic", "Epic description ", Status.NEW);
        int epicId = manager.createNewEpic(epic);

        Subtask task = new Subtask("SubTask", "SubTask1 description",Status.NEW,epicId);
        manager.createNewSubTask(task);
        Task savedSubtask = manager.getSubTaskById(epicId+1);
        assertNull(savedSubtask, "Объект должен быть пустым");
    }

    @Test
    public void testRemoveSubtask(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);
        manager.removeTaskById(taskId);

        Task removedTask = manager.getTaskById(taskId);
        assertNull(removedTask, "Объект должен быть пустым");

    }

    @Test
    public void testRemoveSubtaskByIdWithEmptyList(){
        assertDoesNotThrow(()->manager.removeTaskById(1), "Удаление задачи из пустого списка недолжно выбрасывать исключение");
    }

    @Test
    public void testRemoveSubtaskByIdWithWrongId(){
        Task task = new Task("Task", "Task1 description",Status.NEW);
        int taskId = manager.createNewTask(task);
        assertDoesNotThrow(()->manager.removeTaskById(taskId+1), "Удаление задачи с несуществующим id выбрасывать исключение");
    }

}