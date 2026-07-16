public class Managers {

    public static TaskManager getDefault(){
//        return new InMemoryTaskManager(getDefaultHistory());
       return new FileBackedTaskManager( "C:\\Users\\tvi-v\\IdeaProjects\\taskManager\\data.csv");
    }

    public static HistoryManager getDefaultHistory(){
        return new InMemoryHistoryManager();
    };
}
