package plum_demo.services;

import com.appslandia.common.jpa.JpaEntityManager;
import com.appslandia.common.utils.Asserts;
import com.appslandia.common.utils.ModelUtils;
import com.appslandia.plum.oauth2.OAuth2AccountService;
import com.appslandia.plum.oauth2.OAuth2Providers;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import plum_demo.entities.Account;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Named(Modules.CUST)
public class AccountService implements OAuth2AccountService {

  @Inject
  private JpaEntityManager em;

  public Account getByPk(int accountId) {
    return em.find(Account.class, accountId);
  }

  @Transactional
  public int save(Account account) {
    if (account.getAccountId() == null) {
      em.persistAndFlush(account);
      return account.getAccountId();
    }

    var dbAccount = em.find(Account.class, account.getAccountId());
    Asserts.notNull(dbAccount);
    ModelUtils.copyProps(dbAccount, account, "firstName", "lastName");

    return dbAccount.getAccountId();
  }

  @Override
  public Account getBySubject(String subject, String provider) {
    var jpql = """
        SELECT a FROM Account a
        WHERE (:provider = :google AND a.google_sub = :subject)
           OR (:provider = :facebook AND a.facebook_sub = :subject)
        """;

    return em.createQuery(jpql, Account.class).setParameter("provider", provider)
        .setParameter("google", OAuth2Providers.PROVIDER_GOOGLE)
        .setParameter("facebook", OAuth2Providers.PROVIDER_FACEBOOK).setParameter("subject", subject)
        .getSingleResultOrNull();
  }

  @Override
  public Account getByEmail(String email) {
    return em.createQuery("""
        SELECT a FROM Account a
        WHERE a.email = :email
        """, Account.class).setParameter("email", email).getSingleResultOrNull();
  }

  @Override
  @Transactional
  public void link(String email, String subject, String provider) {
    var dbAccount = getByEmail(email);
    Asserts.notNull(dbAccount);

    if (OAuth2Providers.PROVIDER_GOOGLE.equals(provider)) {
      dbAccount.setGoogle_sub(subject);
      return;
    }

    if (OAuth2Providers.PROVIDER_FACEBOOK.equals(provider)) {
      dbAccount.setFacebook_sub(subject);
      return;
    }

    throw new IllegalArgumentException("Unsupported provider: " + provider);
  }
}
