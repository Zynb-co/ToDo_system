package ir.edu.todo.repository.memory;
import ir.edu.todo.domain.Task; import ir.edu.todo.repository.TaskRepository; import java.util.*;
public class InMemoryTaskRepository implements TaskRepository {
 private final Map<Long,Task> data=new HashMap<>();
 public Optional<Task> findById(long id){return Optional.ofNullable(data.get(id));}
 public List<Task> findByList(long list){return data.values().stream().filter(t->t.listId()==list).sorted(Comparator.comparingLong(Task::id)).toList();}
 public List<Task> findByOwner(long owner){return data.values().stream().filter(t->t.ownerId()==owner).toList();}
 public Task save(Task t){data.put(t.id(),t);return t;} public void delete(long id){data.remove(id);}
}
