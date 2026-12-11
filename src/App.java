import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoList todoList = new TodoList();

        System.out.println("Welcome to the Todo List App!");
        while (true) {
            System.out.println();
            System.out.println("Please enter your choice:");
            System.out.println("1. Add a task");
            System.out.println("2. Remove a task");
            System.out.println("3. Mark a task as done");
            System.out.println("4. List all tasks");
            System.out.println("5. Find a task by ID");
            System.out.println("0. Exit");

            Integer choice = readInt(scanner);
            if (choice == null) {
                if (!scanner.hasNextLine()) break; // girdi bitti (Ctrl+Z / Ctrl+D)
                System.out.println("Please enter a number from the menu.");
                continue;
            }

            switch (choice) {
                case 1: {
                    System.out.println("Enter title:");
                    String title = readLine(scanner);
                    if (title == null || title.isBlank()) {
                        System.out.println("Title cannot be empty.");
                        break;
                    }
                    Task task = todoList.addTask(title.trim());
                    System.out.println("Added: " + task);
                    break;
                }
                case 2: {
                    System.out.println("Enter ID to remove:");
                    Integer id = readInt(scanner);
                    if (id != null && todoList.removeTask(id)) {
                        System.out.println("Removed task #" + id);
                    } else {
                        System.out.println("No task with that ID.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter ID to mark as done:");
                    Integer id = readInt(scanner);
                    if (id != null && todoList.markDone(id)) {
                        System.out.println("Marked task #" + id + " as done.");
                    } else {
                        System.out.println("No task with that ID.");
                    }
                    break;
                }
                case 4:
                    if (todoList.size() == 0) {
                        System.out.println("No tasks yet.");
                    }
                    for (Task task : todoList.getTasks()) {
                        System.out.println(task);
                    }
                    break;
                case 5: {
                    System.out.println("Enter ID to find:");
                    Integer id = readInt(scanner);
                    Task task = (id == null) ? null : todoList.findById(id);
                    System.out.println(task != null ? task : "No task with that ID.");
                    break;
                }
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown choice: " + choice);
            }
        }
    }

    // Neden nextLine? scanner.next() sadece BİR kelime okur: "Süt al" yazınca
    // başlık "Süt" olur, "al" ise bir sonraki nextInt()'e gider ve program
    // InputMismatchException ile çöker. Satırın tamamını okuyup kendimiz
    // çevirirsek ne yazılırsa yazılsın program çökmez.
    static String readLine(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    // Sayı değilse null döner (çökmek yerine).
    static Integer readInt(Scanner scanner) {
        String line = readLine(scanner);
        if (line == null) return null;
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
