package ir.edu.todo.service;
import ir.edu.todo.domain.*; import ir.edu.todo.repository.*; import java.time.LocalDate; import java.util.*; import java.util.concurrent.atomic.AtomicLong;
public class TaskService {
 private final TaskRepository tasks; private final TaskListService lists; private final AtomicLong ids=new AtomicLong(1);
 public TaskService(TaskRepository tasks,TaskListService lists){this.tasks=tasks;this.lists=lists;}
 public Task add(long owner,long listId,String title,Priority priority,LocalDate due){lists.owned(owner,listId);String t=validTitle(title);validPriority(priority);validDate(due);
  return tasks.save(new Task(ids.getAndIncrement(),owner,listId,t,priority,due));}
 public List<Task> inList(long owner,long listId){lists.owned(owner,listId);return tasks.findByList(listId).stream().filter(t->t.ownerId()==owner).toList();}
 public void edit(long owner,long id,String title,Priority priority,LocalDate due,boolean removeDue){
  Task t=owned(owner,id);if(t.completed())throw new ServiceException("کار انجام‌شده قابل ویرایش نیست.");
  String nt=title==null?t.title():validTitle(title);Priority np=priority==null?t.priority():priority;validPriority(np);
  LocalDate nd=removeDue?null:(due==null?t.dueDate():due);validDate(nd);t.update(nt,np,nd);
 }
 public void setCompleted(long owner,long id,boolean completed){Task t=owned(owner,id);if(t.completed()==completed)throw new ServiceException("وضعیت درخواستی با وضعیت فعلی یکسان است.");t.setCompleted(completed);}
 public void delete(long owner,long id){owned(owner,id);tasks.delete(id);}
 public List<Task> overdue(long owner,LocalDate today){return tasks.findByOwner(owner).stream().filter(t->!t.completed()&&t.dueDate()!=null&&t.dueDate().isBefore(today))
  .sorted(Comparator.comparing(Task::dueDate).thenComparingLong(Task::id)).toList();}
 /** اگر کار وجود نداشته باشد یا مال کاربر نباشد خطا می‌دهد. */
 public void requireOwned(long owner,long id){owned(owner,id);}
 private Task owned(long owner,long id){Task t=tasks.findById(id).orElseThrow(()->new ServiceException("مورد یافت نشد"));if(t.ownerId()!=owner)throw new ServiceException("مورد یافت نشد");lists.owned(owner,t.listId());return t;}
 private String validTitle(String s){String t=s==null?"":s.trim();if(t.length()<1||t.length()>80)throw new ServiceException("عنوان باید بین ۱ تا ۸۰ نویسه باشد.");return t;}
 private void validPriority(Priority p){if(p==null)throw new ServiceException("اولویت نامعتبر است.");}
 private void validDate(LocalDate d){if(d!=null&&d.isBefore(LocalDate.now()))throw new ServiceException("مهلت باید از امروز به بعد باشد.");}
}
