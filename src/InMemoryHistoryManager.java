import java.util.*;

public class InMemoryHistoryManager implements HistoryManager {
    class Node<T>{
        public T task;
        public Node<T> next;
        public Node<T> prev;

        public Node(Node<T> prev, T data, Node<T> next){
            this.task = data;
            this.next = next;
            this.prev = prev;
        }
    }

    Map<Integer, Node<Task>> historyIndexes =  new HashMap<>();

    private Node<Task> head;
    private Node<Task> tail;

    private int size = 0;

    public int getSize() {
        return size;
    }

    @Override
    public void add(Task task) {
        //System.out.println(task.id + " --- " + task.name + " Количество элементов с уникальным id : "+getSize());

        if (historyIndexes.containsKey(task.getId())){
            removeNode(historyIndexes.get(task.getId()));
            // удаляем удаленные из связанного списка элемент из hashMap
            historyIndexes.remove(task.getId());
            linkLast(task);
        }else{
            if (getSize()==10){ // Если элементов 10, то удаляется первый из списка (Головной) элемент
               // System.out.println("Достигнуто количество просмотров 10 элементов удаляем элемент " + head.task.id );
                historyIndexes.remove(head.task.getId());
                removeNode(head);
                size--;
            }
            linkLast(task);
            size ++;
        }
    }

    @Override
    public void remove(int id){
        if (historyIndexes.containsKey(id)){
            removeNode(historyIndexes.get(id));
            historyIndexes.remove(id);
        }
    }

    private void linkLast (Task task){
        final Node<Task> oldTail = tail;
        final Node<Task> newNode = new Node<>(oldTail, task, null);
        tail = newNode;
        if (oldTail == null) {
            head = newNode;
        }else{
            oldTail.next = newNode;
        }
        historyIndexes.put(task.getId(), newNode);

    }

    private void removeNode(Node<Task> nodeToRemove){
        if (nodeToRemove.prev != null){
            nodeToRemove.prev.next = nodeToRemove.next;
        }else { // если предыдущего элемента нет, то это голова
            head = nodeToRemove.next;
        }

        if (nodeToRemove.next!= null){
            nodeToRemove.next.prev = nodeToRemove.prev;

        }else {// если следующего узла нет, то это хвост
            tail = nodeToRemove.prev;
        }

    }


    private List<Task> getTasks(){
        Node<Task> node = head;
        List <Task> tasks = new ArrayList<>();

        while (node!=tail){
            tasks.add(node.task);
            node = node.next;
        }
        if(node!= null){
            tasks.add(node.task);
        }
        return tasks;
    }

    @Override
    public List<Task> getHistory() {
        return this.getTasks();
    }

}
