import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    // static: tüm Task nesnelerinin PAYLAŞTIĞI tek sayaç.
    // Her yeni görev bir sonraki numarayı alır; silinen görevin numarası
    // bir daha kullanılmaz. Böylece ID, listedeki sıradan bağımsız olur.
    private static int nextId = 1;

    // final: ID bir kez verilir, sonra değişmez.
    private final int id;
    private String title;
    private boolean done;
    private final LocalDateTime createdAt;

    Task(String title) {
        this.id = nextId++;
        this.title = title;
        this.done = false;
        this.createdAt = LocalDateTime.now();
    }

    // Getter'lar: alanlar private, dışarıdan sadece okunabilir.
    int getId() { return id; }
    String getTitle() { return title; }
    boolean isDone() { return done; }
    LocalDateTime getCreatedAt() { return createdAt; }

    // Setter'lar: değişiklik sadece bu metotlarla yapılır.
    void setTitle(String title) { this.title = title; }
    void markDone() { this.done = true; }

    // System.out.println(task) yazınca Java bu metodu çağırır.
    // Yazmazsak "Task@1b6d3586" gibi anlamsız bir metin çıkar.
    @Override
    public String toString() {
        String time = createdAt.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
        return "#" + id + " [" + (done ? "x" : " ") + "] " + title + "  (" + time + ")";
    }
}
