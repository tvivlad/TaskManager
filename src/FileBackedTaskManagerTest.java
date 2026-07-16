import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FileBackedTaskManagerTest extends TaskManagerTest<FileBackedTaskManager>{
    @Override
    @BeforeEach
    public void initManager(){
        manager = new FileBackedTaskManager("datatest.csv");
    }

    @Test
    public void saveEmptyTaskList(){
        manager.save();
    }
}
