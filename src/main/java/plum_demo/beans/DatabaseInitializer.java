package plum_demo.beans;

import java.time.LocalDate;

import com.appslandia.common.utils.RandomUtils;
import com.appslandia.common.utils.SecureRandoms;
import com.appslandia.plum.base.AppLogger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.ServletContext;
import plum_demo.entities.Account;
import plum_demo.entities.User;
import plum_demo.services.AccountService;
import plum_demo.services.UserService;
import plum_demo.utils.Divisions;
import plum_demo.utils.Modules;
import plum_demo.utils.PasswordUtils;
import plum_demo.utils.UserUtils;

/**
 *
 * @author Loc Ha
 *
 */
@Dependent
public class DatabaseInitializer {

  @Inject
  private UserService userService;

  @Inject
  @Named(Modules.CUST)
  private AccountService accountService;

  @Inject
  protected AppLogger appLogger;

  public void loadData(@Observes @Initialized(ApplicationScoped.class) ServletContext ctx) {
    appLogger.info("Initializing sample credentials.");

    setupUsers();
    setupAccounts();
  }

  private void setupAccounts() {
    try {
      var account = new Account();
      account.setEmail("account1@gmail.com");
      account.setPassword(PasswordUtils.hashPassword("password"));

      account.setFirstName("Ethan");
      account.setLastName("Miller");
      account.setActive(true);

      accountService.save(account);

      account = new Account();
      account.setEmail("account2@gmail.com");
      account.setPassword(PasswordUtils.hashPassword("password"));

      account.setFirstName("Sophia");
      account.setLastName("Bennett");
      account.setActive(false);
      accountService.save(account);

    } catch (Exception ex) {
      appLogger.error(ex);
    }
  }

  private void setupUsers() {
    try {
      var user = new User("admin", PasswordUtils.hashPassword("password"), Divisions.DIVISION_IT, UserUtils.ROLE_ADMIN);

      user.setDob(LocalDate.of(2000, 1, 1));
      userService.save(user);

      user = new User("locha", PasswordUtils.hashPassword("password"), Divisions.DIVISION_IT, UserUtils.ROLE_MANAGER);

      user.setDob(LocalDate.of(2000, 1, 2));
      userService.save(user);

      for (var i = 1; i <= 100; i++) {
        int divisionId = RandomUtils.nextInt(1, 3, SecureRandoms.getInstance());

        user = new User("user" + i, PasswordUtils.hashPassword("password"), divisionId, UserUtils.ROLE_MANAGER);
        user.setDob(LocalDate.of(2000, 1, (i - 1) % 30 + 1));

        if (i % 3 == 0) {
          user.setActive(false);
        }
        userService.save(user);
      }

    } catch (Exception ex) {
      appLogger.error(ex);
    }
  }
}
