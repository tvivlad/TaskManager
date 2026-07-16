import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HistoryManagerTest {
    HistoryManager historyManager;
    Task task1, task2, task3, task4, task5;

    @BeforeEach
    void initHistory(){
        historyManager = new InMemoryHistoryManager();
        task1 = new Task(1, "Task1", "Task1 description", Status.NEW);
        task2 = new Task(2, "Task2", "Task2 description", Status.NEW);
        task3 = new Task(3, "Task3", "Task3 description", Status.NEW);
        task4 = new Task(4, "Task4", "Task4 description", Status.NEW);
        task5 = new Task(5, "Task5", "Task5 description", Status.NEW);
    }
    @Test
    void addTest() {

        historyManager.add(task1);
        historyManager.add(task2);
        historyManager.add(task3);
        historyManager.add(task4);
        historyManager.add(task5);

        List<Task> historyList = historyManager.getHistory();
        assertNotNull(historyList, "История не пустая");
        assertEquals(5, historyList.size(), "Размер истории равен 5");
        assertEquals(task1, historyList.get(0), "Первым элементом в истории просмотров должен быть task1");
        assertEquals(task2, historyList.get(1), "Вторым элементом в истории просмотров должен быть task2");
        assertEquals(task3, historyList.get(2), "Третьим элементом в истории просмотров должен быть task3");
        assertEquals(task5, historyList.get(4), "Пятым элементом в истории просмотров должен быть task5");
    }

    @Test
    void addWithDublicatesTest(){
        historyManager.add(task1);
        historyManager.add(task2);
        historyManager.add(task1);
        historyManager.add(task3);

        List<Task> historyList = historyManager.getHistory();

        assertEquals(task2, historyList.get(0), "Первым элементом в истории просмотров должен быть task2");
        assertEquals(task1, historyList.get(1), "Вторым элементом в истории просмотров должен быть task1");
        assertEquals(task3, historyList.get(2), "Третьим элементом в истории просмотров должен быть task3");
    }
    @Test
    void removeInTheMiddleTest() {
        historyManager.add(task1);
        historyManager.add(task2);
        historyManager.add(task3);
        historyManager.add(task4);
        historyManager.add(task5);

        historyManager.remove(3);

        List<Task> historyList = historyManager.getHistory();

        assertEquals(task1, historyList.get(0), "Первым элементом в истории просмотров должен быть task1");
        assertEquals(task2, historyList.get(1), "Вторым элементом в истории просмотров должен быть task2");
        assertEquals(task4, historyList.get(2), "Третьим элементом в истории просмотров должен быть task4");
    }
    @Test
    void removeAtTheBeginningTest() {
        historyManager.add(task1);
        historyManager.add(task2);
        historyManager.add(task3);
        historyManager.add(task4);
        historyManager.add(task5);

        historyManager.remove(1);

        List<Task> historyList = historyManager.getHistory();

        assertEquals(task2, historyList.get(0), "Первым элементом в истории просмотров должен быть task2");
        assertEquals(task3, historyList.get(1), "Вторым элементом в истории просмотров должен быть task3");
        assertEquals(task4, historyList.get(2), "Третьим элементом в истории просмотров должен быть task4");
    }
    @Test
    void removeAtTheEndTest() {
        historyManager.add(task1);
        historyManager.add(task2);
        historyManager.add(task3);
        historyManager.add(task4);
        historyManager.add(task5);

        historyManager.remove(5);

        List<Task> historyList = historyManager.getHistory();
        assertThrows(IndexOutOfBoundsException.class,()-> historyList.get(5), "По данному индексу должна выдаваться ошибка");
    }

    @Test
    void removeFromEmptyHistory() {
        List<Task> historyList = historyManager.getHistory();
        assertNotNull(historyList, "История не должна быть null");
        assertTrue(historyList.isEmpty(), "История должна быть пустой");

    }

}