import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

// Basit testler: JUnit kurmadan, düz Java ile.
// Çalıştırma: README'deki "Testler" bölümüne bak.
public class TodoListTest {
    static int passed = 0, failed = 0;

    static void check(boolean condition, String name) {
        if (condition) { passed++; System.out.println("  OK   " + name); }
        else { failed++; System.out.println("  FAIL " + name); }
    }

    public static void main(String[] args) {
        TodoList list = new TodoList();
        Task a = list.addTask("Süt al");
        Task b = list.addTask("Ödev yap");
        Task c = list.addTask("Kod yaz");

        check(a.getId() != b.getId() && b.getId() != c.getId(), "every task gets a different ID");
        check(list.findById(b.getId()) == b, "findById returns the right task");
        check(list.findById(9999) == null, "unknown ID returns null (no crash)");

        // Eski hata: remove(index) yanlış görevi siliyordu
        check(list.removeTask(a.getId()), "first task removed");
        check(list.findById(b.getId()) == b && list.findById(c.getId()) == c,
              "other tasks keep their IDs after a remove");
        check(!list.removeTask(a.getId()), "removing the same task twice returns false");
        check(!list.removeTask(-1), "negative ID returns false (no crash)");

        check(list.markDone(c.getId()) && c.isDone(), "markDone works by ID");
        check(!b.isDone(), "other task is not affected");
        check(!list.markDone(9999), "marking an unknown ID returns false");

        Task d = list.addTask("Yeni");
        check(d.getId() > c.getId(), "a removed ID is never reused");
        check(list.size() == 3, "list size is correct");
        check(c.toString().contains("Kod yaz") && c.toString().contains("[x]"),
              "toString shows title and status");

        // Uygulamayı gerçek klavye girdisiyle dene (System.in'i değiştirerek)
        String out = runApp("1\nSüt al ve ekmek\nabc\n2\nbeş\n5\n424242\n4\n0\n");
        check(out.contains("Süt al ve ekmek"), "multi-word title is saved in full");
        check(out.contains("Please enter a number"), "typing text instead of a number does not crash");
        check(out.contains("Goodbye!"), "0 exits the app");

        String eof = runApp("1\n");
        check(!eof.contains("Exception"), "no crash or endless loop when input ends");

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }

    static String runApp(String input) {
        PrintStream oldOut = System.out;
        java.io.InputStream oldIn = System.in;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            App.main(new String[0]);
        } catch (Exception e) {
            return buffer.toString(StandardCharsets.UTF_8) + "\nException: " + e;
        } finally {
            System.setOut(oldOut);
            System.setIn(oldIn);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
