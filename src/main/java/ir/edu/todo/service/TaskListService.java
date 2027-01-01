package ir.edu.todo.service;
import ir.edu.todo.domain.*; import ir.edu.todo.repository.*; import java.util.*; import java.util.concurrent.atomic.AtomicLong;
public class TaskListService {
 private final ListRepository lists; private final TaskRepository tasks; private final AtomicLong ids=new AtomicLong(1);
 public TaskListService(ListRepository lists,TaskRepository tasks){this.lists=lists;this.tasks=tasks;}
 public TaskList create(long owner,String raw){String n=raw==null?"":raw.trim();if(n.length()<1||n.length()>40)throw new ServiceException("نام فهرست باید بین ۱ تا ۴۰ نویسه باشد.");
  if(lists.existsByOwnerAndName(owner,n))throw new ServiceException("این نام برای فهرست‌های شما تکراری است.");return lists.save(new TaskList(ids.getAndIncrement(),owner,n));}
 public List<TaskList> all(long owner){return lists.findByOwner(owner);}
 public long remaining(long owner,long listId){TaskList l=owned(owner,listId);return tasks.findByList(l.id()).stream().filter(t->!t.completed()).count();}
 public void delete(long owner,long id){owned(owner,id);if(!tasks.findByList(id).isEmpty())throw new ServiceException("فقط فهرست کاملاً خالی قابل حذف است.");lists.delete(id);}
 public TaskList owned(long owner,long id){TaskList l=lists.findById(id).orElseThrow(()->new ServiceException("مورد یافت نشد"));if(l.ownerId()!=owner)throw new ServiceException("مورد یافت نشد");return l;}
}
