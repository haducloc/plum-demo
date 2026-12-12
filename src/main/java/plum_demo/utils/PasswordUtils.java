package plum_demo.utils;

import com.appslandia.common.crypto.CryptoException;
import com.appslandia.common.crypto.CryptoUtils;
import com.appslandia.common.crypto.PasswordHasher;
import com.appslandia.common.crypto.PbeKeyDeriver;
import com.appslandia.common.crypto.Pbkdf2PasswordHasher;

/**
 *
 * @author Loc Ha
 *
 */
public class PasswordUtils {

  static final PasswordHasher PASSWORD_DIGESTER = new Pbkdf2PasswordHasher().setPbeKeyDeriver(new PbeKeyDeriver()
      .setKdfAlgorithm("PBKDF2WithHmacSHA256").setKeySize(32).setIterationCount(50_000).setSaltSize(16));

  public static String hashPassword(String password) {
    var pwdChars = password.toCharArray();
    try {
      return PASSWORD_DIGESTER.hash(pwdChars);

    } finally {
      CryptoUtils.clear(pwdChars);
    }
  }

  public static boolean verifyPassword(String password, String hashedPassword) {
    var pwdChars = password.toCharArray();
    try {

      return PASSWORD_DIGESTER.verify(pwdChars, hashedPassword);

    } catch (CryptoException ex) {
      return false;

    } finally {
      CryptoUtils.clear(pwdChars);
    }
  }
}
