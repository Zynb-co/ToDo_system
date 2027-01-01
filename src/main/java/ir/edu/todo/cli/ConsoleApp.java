package ir.edu.todo.cli;
import ir.edu.todo.domain.*; import ir.edu.todo.repository.DataAccessException; import ir.edu.todo.service.*; import java.time.LocalDate; import java.util.*;
public class ConsoleApp {
 private final AccountService accounts; private final TaskListService lists; private final TaskService tasks; private final Scanner in=new Scanner(System.in); private User session;
 public ConsoleApp(AccountService a,TaskListService l,TaskService t){accounts=a;lists=l;tasks=t;}
 public void run(){System.out.println("مدیریت کارها | برای خروج از برنامه عدد 0 را وارد کنید.");
  while(true){try{if(session==null)guestMenu();else userMenu();}catch(ServiceException e){System.out.println("خطا: "+e.getMessage());}catch(NoSuchElementException e){return;}catch(DataAccessException e){System.out.println("خطا در دسترسی به داده‌ها.");}catch(Exception e){System.out.println("ورودی نامعتبر است.");}}
 }
 private void guestMenu(){System.out.println("\n1 ثبت‌نام | 2 ورود | 0 خروج");String c=in.nextLine().trim();switch(c){
  case "1"->{System.out.print("نام کاربری: ");String u=in.nextLine();System.out.print("رمز عبور: ");String p=in.nextLine();accounts.register(u,p);System.out.println("ثبت‌نام موفق بود.");}
  case "2"->{System.out.print("نام کاربری: ");String u=in.nextLine();System.out.print("رمز عبور: ");String p=in.nextLine();session=accounts.login(u,p);System.out.println("خوش آمدید "+session.username());}
  case "0"->System.exit(0);default->System.out.println("گزینه نامعتبر.");}}
 private void userMenu(){System.out.println("\nکاربر: "+session.username()+" | 1 ایجاد فهرست | 2 فهرست‌ها | 3 حذف فهرست | 4 افزودن کار | 5 مشاهده کارها | 6 ویرایش کار | 7 تغییر وضعیت | 8 حذف کار | 9 عقب‌افتاده‌ها | 10 خروج از حساب | 0 پایان");
  String c=in.nextLine().trim();long uid=session.id();switch(c){
   case "1"->{System.out.print("نام فهرست: ");System.out.println("شناسه فهرست: "+lists.create(uid,in.nextLine()).id());}
   case "2"->{var all=lists.all(uid);if(all.isEmpty())System.out.println("هنوز فهرستی ندارید.");for(var l:all)System.out.println(l.id()+" | "+l.name()+" | باقیمانده: "+lists.remaining(uid,l.id()));}
   case "3"->{long id=number("شناسه فهرست: ");lists.delete(uid,id);System.out.println("فهرست حذف شد.");}
   case "4"->{long lid=number("شناسه فهرست: ");System.out.print("عنوان: ");String title=in.nextLine();Priority p=priority();LocalDate d=dateOptional();System.out.println("شناسه کار: "+tasks.add(uid,lid,title,p,d).id());}
   case "5"->{long lid=number("شناسه فهرست: ");var ts=tasks.inList(uid,lid);if(ts.isEmpty())System.out.println("این فهرست خالی است.");for(Task t:ts)show(t);}
   case "6"->{long id=number("شناسه کار: ");System.out.print("عنوان جدید (خالی=بدون تغییر): ");String title=in.nextLine();System.out.print("اولویت جدید (کم/متوسط/زیاد/خالی): ");String ps=in.nextLine().trim();Priority p=ps.isEmpty()?null:parsePriority(ps);System.out.print("مهلت جدید (YYYY-MM-DD، خالی=بدون تغییر، -=حذف): ");String ds=in.nextLine().trim();boolean rm=ds.equals("-");LocalDate d=ds.isEmpty()||rm?null:LocalDate.parse(ds);tasks.edit(uid,id,title.isBlank()?null:title,p,d,rm);System.out.println("ویرایش شد.");}
   case "7"->{long id=number("شناسه کار: ");System.out.print("وضعیت جدید (1 انجام‌شده، 0 انجام‌نشده): ");String s=in.nextLine().trim();if(!s.equals("0")&&!s.equals("1"))throw new ServiceException("وضعیت فقط باید ۰ یا ۱ باشد.");tasks.setCompleted(uid,id,s.equals("1"));System.out.println("وضعیت تغییر کرد.");}
   case "8"->{long id=number("شناسه کار: ");tasks.requireOwned(uid,id);System.out.print("حذف شود؟ (بله/خیر): ");if(in.nextLine().trim().equals("بله")){tasks.delete(uid,id);System.out.println("حذف شد.");}else System.out.println("عملیات لغو شد.");}
   case "9"->{var ts=tasks.overdue(uid,LocalDate.now());if(ts.isEmpty())System.out.println("کار عقب‌افتاده‌ای ندارید.");for(Task t:ts){System.out.print("فهرست "+lists.owned(uid,t.listId()).name()+" | ");show(t);}}
   case "10"->{session=null;System.out.println("خارج شدید.");}
   case "0"->System.exit(0);default->System.out.println("گزینه نامعتبر.");}}
 private long number(String label){System.out.print(label);return Long.parseLong(in.nextLine().trim());}
 private Priority priority(){System.out.print("اولویت (کم/متوسط/زیاد): ");return parsePriority(in.nextLine());}
 private Priority parsePriority(String s){return switch(s.trim()){case "کم","LOW","low"->Priority.LOW;case "متوسط","MEDIUM","medium"->Priority.MEDIUM;case "زیاد","HIGH","high"->Priority.HIGH;default->throw new ServiceException("اولویت باید کم، متوسط یا زیاد باشد.");};}
 private LocalDate dateOptional(){System.out.print("مهلت YYYY-MM-DD یا خالی: ");String s=in.nextLine().trim();return s.isEmpty()?null:LocalDate.parse(s);}
 private void show(Task t){System.out.println(t.id()+" | "+t.title()+" | "+t.priority()+" | "+(t.dueDate()==null?"بدون مهلت":t.dueDate())+" | "+(t.completed()?"انجام‌شده":"انجام‌نشده"));}
}
