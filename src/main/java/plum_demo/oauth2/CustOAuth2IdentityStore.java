package plum_demo.oauth2;

import java.util.Set;

import com.appslandia.plum.base.AuthPrincipal;
import com.appslandia.plum.base.AuthResult;
import com.appslandia.plum.oauth2.OAuth2IdentityStore;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import plum_demo.services.AccountService;
import plum_demo.utils.CustUtils;
import plum_demo.utils.Modules;

@ApplicationScoped
public class CustOAuth2IdentityStore extends OAuth2IdentityStore {

  @Inject
  @Named(Modules.CUST)
  protected AccountService accountService;

  @Override
  public Set<String> validationModules() {
    return Set.of(Modules.CUST);
  }

  @Override
  protected AuthResult doValidate(String module, String provider, String subject) {
    // Find account
    var account = accountService.getBySubject(subject, provider);

    if (account == null) {
      return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_INVALID);
    }

    if (!account.isActive()) {
      return AuthResult.toInvalidResult(AuthResult.CREDENTIAL_DEACTIVATED);
    }

    var authPrincipal = new AuthPrincipal(storeId(), module, account.getEmail(),
        CustUtils.toPrincipalAttributes(account));

    return new AuthResult(authPrincipal, Set.of());
  }
}
