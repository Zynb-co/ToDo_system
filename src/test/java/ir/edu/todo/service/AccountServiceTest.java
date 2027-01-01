package ir.edu.todo.service;
import ir.edu.todo.repository.memory.InMemoryUserRepository; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class AccountServiceTest {
 @Test void registersAndAuthenticates(){var s=new AccountService(new InMemoryUserRepository(),new Pbkdf2PasswordHasher());s.register(" alice ","password8");assertEquals("alice",s.login("alice","password8").username());}
 @Test void rejectsShortPassword(){var s=new AccountService(new InMemoryUserRepository(),new Pbkdf2PasswordHasher());assertThrows(ServiceException.class,()->s.register("bob","123")); }
 @Test void rejectsDuplicateUsernameAfterTrim(){var s=new AccountService(new InMemoryUserRepository(),new Pbkdf2PasswordHasher());s.register("bob","password8");assertThrows(ServiceException.class,()->s.register(" bob ","password9"));}
}
