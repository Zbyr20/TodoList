import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
         TodoList todoList = new TodoList();
        while(true){
            System.out.println("Welcome to the Todo List App!");
        System.out.println("Please enter your choice:");
        System.out.println("1. Add a task");
        System.out.println("2. Remove a task");
        System.out.println("3. Mark a task as done");
        System.out.println("4. List all tasks");
        System.out.println("5. Find a task by ID");
        int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter tittle");
                    String tittle = scanner.next();
                     
                    todoList.addTask(tittle);
                    break;
                case 2:
                    System.out.println("Enter ıd for remove a task");
                    int id = scanner.nextInt();
                   
                    todoList.removeTask(id);
                    break;
                case 3:
                    System.out.println("Enter ıd for mark a task as done");
                    int id2 = scanner.nextInt();
                     
                    todoList.markDone(id2);
                    break;
                case 4:
                    todoList.listAll();
                    break;
                case 5:
                    System.out.println("Enter ıd to find a task");
                    int id3 = scanner.nextInt();
                    todoList.findById(id3);
                    break;
            }
        }
    }
}