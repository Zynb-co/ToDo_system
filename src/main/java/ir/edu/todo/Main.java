package ir.edu.todo;
import ir.edu.todo.cli.ConsoleApp; import ir.edu.todo.repository.memory.*; import ir.edu.todo.service.*;
public class Main {
 public static void main(String[] args){
  var ur=new InMemoryUserRepository();var lr=new InMemoryListRepository();var tr=new InMemoryTaskRepository();
  var account=new AccountService(ur,new Pbkdf2PasswordHasher());var listService=new TaskListService(lr,tr);var taskService=new TaskService(tr,listService);
  new ConsoleApp(account,listService,taskService).run();
 }
}
