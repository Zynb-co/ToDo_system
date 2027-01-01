package ir.edu.todo.domain;
import java.util.Objects;
public class User {
    private final long id; private final String username; private final String passwordHash;
    public User(long id, String username, String passwordHash) {
        this.id=id; this.username=Objects.requireNonNull(username); this.passwordHash=Objects.requireNonNull(passwordHash);
    }
    public long id(){return id;} public String username(){return username;} public String passwordHash(){return passwordHash;}
}
