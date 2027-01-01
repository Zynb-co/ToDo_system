package ir.edu.todo.domain;
import java.time.LocalDate;
import java.util.Objects;
public class Task {
    private final long id, ownerId, listId; private String title; private Priority priority;
    private LocalDate dueDate; private boolean completed;
    public Task(long id,long ownerId,long listId,String title,Priority priority,LocalDate dueDate){
        this.id=id;this.ownerId=ownerId;this.listId=listId;this.title=Objects.requireNonNull(title);
        this.priority=Objects.requireNonNull(priority);this.dueDate=dueDate;this.completed=false;
    }
    public long id(){return id;} public long ownerId(){return ownerId;} public long listId(){return listId;}
    public String title(){return title;} public Priority priority(){return priority;}
    public LocalDate dueDate(){return dueDate;} public boolean completed(){return completed;}
    public void update(String title,Priority priority,LocalDate dueDate){this.title=title;this.priority=priority;this.dueDate=dueDate;}
    public void setCompleted(boolean value){completed=value;}
}
