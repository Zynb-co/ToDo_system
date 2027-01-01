package ir.edu.todo.service;
import ir.edu.todo.domain.*;import ir.edu.todo.repository.memory.*;import org.junit.jupiter.api.Test;import java.time.LocalDate;import static org.junit.jupiter.api.Assertions.*;
class TaskServiceTest {
 private record Fixture(TaskListService lists,TaskService tasks){}
 private Fixture setup(){var lr=new InMemoryListRepository();var tr=new InMemoryTaskRepository();var ls=new TaskListService(lr,tr);return new Fixture(ls,new TaskService(tr,ls));}
 @Test void listCannotBeDeletedWhenItContainsCompletedTask(){var f=setup();var l=f.lists.create(1,"Work");var t=f.tasks.add(1,l.id(),"Task",Priority.HIGH,null);f.tasks.setCompleted(1,t.id(),true);assertThrows(ServiceException.class,()->f.lists.delete(1,l.id()));}
 @Test void completedTaskCannotBeEdited(){var f=setup();var l=f.lists.create(1,"Work");var t=f.tasks.add(1,l.id(),"Task",Priority.LOW,null);f.tasks.setCompleted(1,t.id(),true);assertThrows(ServiceException.class,()->f.tasks.edit(1,t.id(),"Changed",null,null,false));}
 @Test void overdueTasksAreSortedByDateThenId(){var f=setup();var l=f.lists.create(1,"Work");var a=f.tasks.add(1,l.id(),"A",Priority.LOW,null);a.update("a",Priority.LOW,LocalDate.now().minusDays(3));var b=f.tasks.add(1,l.id(),"B",Priority.LOW,null);b.update("b",Priority.LOW,LocalDate.now().minusDays(1));assertEquals(a.id(),f.tasks.overdue(1,LocalDate.now()).get(0).id());assertEquals(2,f.tasks.overdue(1,LocalDate.now()).size());}
 @Test void foreignTaskLooksNotFound(){var f=setup();var l=f.lists.create(1,"Work");var t=f.tasks.add(1,l.id(),"Task",Priority.LOW,null);assertThrows(ServiceException.class,()->f.tasks.delete(2,t.id()));}
}
