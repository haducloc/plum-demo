package plum_demo.auth;

import java.util.Set;

import com.appslandia.plum.base.AuthPrincipal;
import com.appslandia.plum.base.AuthResult;
import com.appslandia.plum.remme.RemMeTokenIdentityStore;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import plum_demo.services.AccountService;
import plum_demo.services.UserService;
import plum_demo.utils.CustUtils;
import plum_demo.utils.Modules;
import plum_demo.utils.UserUtils;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Alternative
@Priority(Interceptor.Priority.APPLICATION)
public class AppRemMeIdentityStore extends RemMeTokenIdentityStore {

  @Inject
  protected UserService userService;

  @Inject
  protected AccountService accountService;

  @Override
  protected AuthResult doValidate(String module, String identity) {
    if (Modules.ADMIN.equals(module)) {
      var userId = Integer.parseInt(identity);

      // Find user
      var user = userService.getByPk(userId);

      // Validate credential?
      if (user == null || !user.isActive()) {
        return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_INVALID);
      }

      var authPrincipal = new AuthPrincipal(null, module, user.getUsername(), UserUtils.toPrincipalAttributes(user));
      return new AuthResult(authPrincipal, user.getRoles());
    }

    if (Modules.CUST.equals(module)) {
      var accountId = Integer.parseInt(identity);

      // Find account
      var account = accountService.getByPk(accountId);

      // Validate credential?
      if (account == null || !account.isActive()) {
        return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_INVALID);
      }

      var authPrincipal = new AuthPrincipal(null, module, account.getEmail(), CustUtils.toPrincipalAttributes(account));
      return new AuthResult(authPrincipal, Set.of());
    }

    return AuthResult.NOT_VALIDATED_RESULT;
  }
}
