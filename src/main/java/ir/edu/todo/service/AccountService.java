package ir.edu.todo.service;
import ir.edu.todo.domain.User; import ir.edu.todo.repository.UserRepository; import java.util.concurrent.atomic.AtomicLong;
public class AccountService {
 private final UserRepository users; private final PasswordHasher hasher; private final AtomicLong ids=new AtomicLong(1);
 public AccountService(UserRepository users,PasswordHasher hasher){this.users=users;this.hasher=hasher;}
 public User register(String username,String password){
  String n=trim(username); if(n.isEmpty())throw new ServiceException("نام کاربری الزامی است.");
  if(password==null||password.length()<8)throw new ServiceException("رمز عبور باید حداقل ۸ نویسه باشد.");
  if(users.findByUsername(n).isPresent())throw new ServiceException("این نام کاربری قبلاً ثبت شده است.");
  return users.save(new User(ids.getAndIncrement(),n,hasher.hash(password)));
 }
 public User login(String username,String password){
  String n=trim(username); User u=users.findByUsername(n).orElseThrow(()->new ServiceException("نام کاربری یا رمز عبور نادرست است."));
  if(password==null||!hasher.verify(password,u.passwordHash()))throw new ServiceException("نام کاربری یا رمز عبور نادرست است."); return u;
 }
 private String trim(String s){return s==null?"":s.trim();}
}
