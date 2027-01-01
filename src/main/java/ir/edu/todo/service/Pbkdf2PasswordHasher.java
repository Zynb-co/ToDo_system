package ir.edu.todo.service;
import javax.crypto.SecretKeyFactory; import javax.crypto.spec.PBEKeySpec; import java.security.SecureRandom; import java.util.Base64;
public class Pbkdf2PasswordHasher implements PasswordHasher {
 private final SecureRandom random=new SecureRandom();
 @Override public String hash(String password){
  try { byte[] salt=new byte[16];random.nextBytes(salt); PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256);
   byte[] key=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
   return Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(key);
  } catch(Exception e){throw new IllegalStateException("Password hashing failed",e);}
 }
 @Override public boolean verify(String password,String encoded){
  try {String[] p=encoded.split(":");byte[] salt=Base64.getDecoder().decode(p[0]);byte[] expected=Base64.getDecoder().decode(p[1]);
   PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256);
   byte[] actual=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
   return java.security.MessageDigest.isEqual(expected,actual);
  }catch(Exception e){return false;}
 }
}
