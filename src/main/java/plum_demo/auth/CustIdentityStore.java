package plum_demo.auth;

import java.util.Set;

import com.appslandia.plum.base.AuthPrincipal;
import com.appslandia.plum.base.AuthResult;
import com.appslandia.plum.base.IdentityStoreBase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import plum_demo.services.AccountService;
import plum_demo.utils.CustUtils;
import plum_demo.utils.Modules;
import plum_demo.utils.PasswordUtils;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class CustIdentityStore extends IdentityStoreBase {

  private static final Set<String> VALIDATION_MODULES = Set.of(Modules.CUST);

  @Inject
  @Named(Modules.CUST)
  protected AccountService accountService;

  @Override
  public Set<String> validationModules() {
    return VALIDATION_MODULES;
  }

  @Override
  protected AuthResult doValidate(String module, Credential credential) {
    if (!(credential instanceof UsernamePasswordCredential userPassCred)) {
      return AuthResult.NOT_VALIDATED_RESULT;
    }

    // Find account
    var account = accountService.getByEmail(userPassCred.getCaller());
    if (account == null) {
      return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_INVALID);
    }

    if (!account.isActive()) {
      return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_DEACTIVATED);
    }

    if (!PasswordUtils.verifyPassword(userPassCred.getPasswordAsString(), account.getPassword())) {
      return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_INVALID);
    }

    var authPrincipal = new AuthPrincipal(storeId(), module, account.getEmail(),
        CustUtils.toPrincipalAttributes(account));

    return new AuthResult(authPrincipal, Set.of());
  }
}
