package ir.edu.todo.service;
public interface PasswordHasher {
 String hash(String password);
 boolean verify(String password,String encoded);
}
