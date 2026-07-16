import org.junit.jupiter.api.BeforeEach;

public class InMemoryTaskManagerTest extends TaskManagerTest<InMemoryTaskManager>{
    @Override
    @BeforeEach
    public void initManager(){
        manager = new InMemoryTaskManager(Managers.getDefaultHistory());
    }
}
