package ir.edu.todo.repository;
/** خطای دسترسی به داده‌ها؛ با «نتیجه خالی» متفاوت است. */
public class DataAccessException extends RuntimeException {
 public DataAccessException(String message, Throwable cause){super(message,cause);}
}
