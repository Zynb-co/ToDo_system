package ir.edu.todo.domain;
import java.util.Objects;
public class TaskList {
    private final long id, ownerId; private final String name;
    public TaskList(long id,long ownerId,String name){this.id=id;this.ownerId=ownerId;this.name=Objects.requireNonNull(name);}
    public long id(){return id;} public long ownerId(){return ownerId;} public String name(){return name;}
}
