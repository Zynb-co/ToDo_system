package ir.edu.todo.repository;
import ir.edu.todo.domain.User;
import java.util.Optional;
public interface UserRepository {
 
 /** اگر کاربر نباشد Optional خالی. خطای دسترسی: {@link DataAccessException}. */
 Optional<User> findByUsername(String username);
 
 /** اگر کاربر نباشد Optional خالی. خطای دسترسی: {@link DataAccessException}. */
 Optional<User> findById(long id);
 
 /** درج یا جایگزینی بر اساس شناسه. خطای دسترسی: {@link DataAccessException}. */
 User save(User user);
}
