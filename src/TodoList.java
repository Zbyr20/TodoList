import java.util.ArrayList;
import java.util.List;

public class TodoList {
    private final ArrayList<Task> tasks = new ArrayList<>();

    Task addTask(String title) {
        Task task = new Task(title);
        tasks.add(task);
        return task;
    }

    // ÖNEMLİ: Eskiden tasks.remove(id) çağrılıyordu. Bu, ID'yi değil
    // listedeki SIRAYI (index, 0'dan başlar) siler. Bir görev silinince
    // diğerlerinin sırası kayar ve yanlış görev silinir; olmayan bir sayı
    // girilince IndexOutOfBoundsException ile program çöker.
    // Artık görevi ID'sine göre arıyoruz ve bulunamazsa false dönüyoruz.
    boolean removeTask(int id) {
        Task task = findById(id);
        if (task == null) return false;
        tasks.remove(task); // nesneyi sil (index'i değil)
        return true;
    }

    boolean markDone(int id) {
        Task task = findById(id);
        if (task == null) return false;
        task.markDone();
        return true;
    }

    // Bulamazsa null döner; ekrana yazmak App'in işi (sorumlulukları ayır).
    Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) return task;
        }
        return null;
    }

    // Dışarıya listenin değiştirilemez bir kopyasını ver.
    List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    int size() {
        return tasks.size();
    }
}
