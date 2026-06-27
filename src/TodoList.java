import java.util.ArrayList;
public class TodoList {
    ArrayList<Task> tasks;
    TodoList(){
        tasks = new ArrayList<>();

    }
    
    void addTask(String title){
        tasks.add(new Task(title));
    }
    void removeTask(int id){
        tasks.remove(id);
    }
    void markDone(int id){
        tasks.get(id).done = true;
    }
    void listAll() {
        for (Task task : tasks) {
            task.getter();
        }
    }
    void findById(int id){
        System.out.println(tasks.get(id));
    }
    
}
