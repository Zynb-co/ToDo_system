package ir.edu.todo.repository;
import ir.edu.todo.domain.TaskList;
import java.util.*;
public interface ListRepository {
 
 /** اگر فهرست نباشد Optional خالی. خطای دسترسی: {@link DataAccessException}. */
 Optional<TaskList> findById(long id); 
 /** مرتب بر اساس شناسه؛ بدون نتیجه: لیست خالی، نه null. خطای دسترسی: {@link DataAccessException}. */
 List<TaskList> findByOwner(long ownerId);
 
 /** false یعنی چنین نامی وجود ندارد. خطای دسترسی: {@link DataAccessException}. */
 boolean existsByOwnerAndName(long ownerId,String name); 
 /** درج یا جایگزینی بر اساس شناسه. خطای دسترسی: {@link DataAccessException}. */
 TaskList save(TaskList list); 
 /** حذف شناسه ناموجود بی‌اثر است. خطای دسترسی: {@link DataAccessException}. */
 void delete(long id);
}
