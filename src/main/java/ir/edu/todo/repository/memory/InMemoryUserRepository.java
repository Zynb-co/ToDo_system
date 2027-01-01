package ir.edu.todo.repository.memory;
import ir.edu.todo.domain.User; import ir.edu.todo.repository.UserRepository; import java.util.*;
public class InMemoryUserRepository implements UserRepository {
 private final Map<Long,User> data=new HashMap<>();
 public Optional<User> findByUsername(String n){return data.values().stream().filter(u->u.username().equals(n)).findFirst();}
 public Optional<User> findById(long id){return Optional.ofNullable(data.get(id));}
 public User save(User u){data.put(u.id(),u);return u;}
}
