package plum_demo.utils;

import java.util.HashMap;
import java.util.Map;

import com.appslandia.plum.base.AuthPrincipal;

import plum_demo.entities.Account;

/**
 *
 * @author Loc Ha
 *
 */
public class CustUtils {

  public static Map<String, Object> toPrincipalAttributes(Account account) {
    Map<String, Object> map = new HashMap<>();

    map.put(AuthPrincipal.ATTRIBUTE_SUB, account.getAccountId());
    map.put(AuthPrincipal.ATTRIBUTE_EMAIL, account.getEmail());
    map.put(AuthPrincipal.ATTRIBUTE_DISPLAY_NAME, account.getFirstName());

    return map;
  }
}
