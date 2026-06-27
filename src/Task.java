import java.time.LocalDateTime;

public class Task{
    static int id;
    String tittle;
    boolean done;
    LocalDateTime cratedAt;
    Task(String tittle){
        this.tittle = tittle;
        this.done = false;
        this.cratedAt = LocalDateTime.now(); 
    }
    void getter(){
        System.out.println("Tittle: " + this.tittle);
        System.out.println("Done: " + this.done);
        System.out.println("Created At: " + this.cratedAt);
 
    }
    void setter(String tittle, boolean done){
        this.tittle = tittle;
        this.done = done;
    }

}