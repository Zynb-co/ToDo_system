package ir.edu.todo.repository;
import ir.edu.todo.domain.Task;
import java.util.*;
public interface TaskRepository {
 
 /** اگر کار نباشد Optional خالی. خطای دسترسی: {@link DataAccessException}. */
 Optional<Task> findById(long id); 
 /** مرتب بر اساس شناسه؛ بدون نتیجه: لیست خالی. خطای دسترسی: {@link DataAccessException}. */
 List<Task> findByList(long listId); 
 /** ترتیب تضمین‌شده ندارد؛ بدون نتیجه: لیست خالی. خطای دسترسی: {@link DataAccessException}. */
 List<Task> findByOwner(long ownerId);
 
 /** درج یا جایگزینی بر اساس شناسه. خطای دسترسی: {@link DataAccessException}. */
 Task save(Task task); 
 /** حذف شناسه ناموجود بی‌اثر است. خطای دسترسی: {@link DataAccessException}. */
 void delete(long id);
}
