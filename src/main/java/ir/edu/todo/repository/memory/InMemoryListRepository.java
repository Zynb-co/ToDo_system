package ir.edu.todo.repository.memory;
import ir.edu.todo.domain.TaskList; import ir.edu.todo.repository.ListRepository; import java.util.*;
public class InMemoryListRepository implements ListRepository {
 private final Map<Long,TaskList> data=new HashMap<>();
 public Optional<TaskList> findById(long id){return Optional.ofNullable(data.get(id));}
 public List<TaskList> findByOwner(long owner){return data.values().stream().filter(x->x.ownerId()==owner).sorted(Comparator.comparingLong(TaskList::id)).toList();}
 public boolean existsByOwnerAndName(long owner,String name){return data.values().stream().anyMatch(x->x.ownerId()==owner&&x.name().equals(name));}
 public TaskList save(TaskList x){data.put(x.id(),x);return x;} public void delete(long id){data.remove(id);}
}
