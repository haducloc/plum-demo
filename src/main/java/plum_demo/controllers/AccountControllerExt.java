package plum_demo.controllers;

import com.appslandia.common.utils.Asserts;
import com.appslandia.common.utils.ModelUtils;
import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.AppLogger;
import com.appslandia.plum.base.Controller;
import com.appslandia.plum.base.EnableCsrf;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGetPost;
import com.appslandia.plum.base.ModelBinder;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.base.RequestContext;
import com.appslandia.plum.oauth2.OAuth2Controller;
import com.appslandia.plum.oauth2.OAuth2Providers;
import com.appslandia.plum.oauth2.OAuth2Registration;
import com.appslandia.plum.results.RedirectResult;
import com.appslandia.plum.results.ViewResult;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletResponse;
import plum_demo.entities.Account;
import plum_demo.services.AccountService;
import plum_demo.utils.Modules;
import plum_demo.utils.PasswordUtils;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.CUST)
@Controller("account")
public class AccountControllerExt extends OAuth2Controller {

  @Inject
  protected AppLogger logger;

  @Inject
  protected ModelBinder modelBinder;

  @Inject
  protected AccountService accountService;

  @HttpGetPost
  @EnableCsrf
  public ActionResult register(HttpActionRequest request, HttpServletResponse response, RequestContext requestContext)
      throws Exception {
    // GET
    if (request.isGetOrHead()) {
      var registration = (OAuth2Registration) request.getSession()
          .getAttribute(OAuth2Registration.SESSION_ATTRIBUTE_ID);

      var model = new Account();
      if (registration != null) {
        ModelUtils.copyProps(model, registration.getUserInfo(), "email", "firstName", "lastName");
      }

      request.setModel(model);
      return ViewResult.DEFAULT;
    }

    // POST
    var model = new Account();
    var modelState = modelBinder.bindModel(request, model);

    modelState.remove("isActive");

    // Model invalid?
    if (!modelState.isValid()) {
      request.setModel(model);
      return ViewResult.DEFAULT;
    }

    try {
      var registration = (OAuth2Registration) request.getSession()
          .getAttribute(OAuth2Registration.SESSION_ATTRIBUTE_ID);

      if (registration != null) {
        Asserts.isTrue(registration.getUserInfo().getEmail().equalsIgnoreCase(model.getEmail()));
      }

      // Hash password
      model.setPassword(PasswordUtils.hashPassword(model.getPassword()));

      if (registration != null) {
        if (registration.getProvider().equals(OAuth2Providers.PROVIDER_GOOGLE)) {
          model.setGoogle_sub(registration.getUserInfo().getSubject());
        }
      }
      model.setActive(true);

      this.accountService.save(model);

      if (registration != null) {
        request.getSession().removeAttribute(OAuth2Registration.SESSION_ATTRIBUTE_ID);
      }
      request.addInfo(request.res("entity.saved_successfully", request.res("account")));

      if (registration != null) {
        return authenticateUser(request, response, registration);
      }
      return new RedirectResult("login", "account");

    } catch (Exception ex) {
      logger.error(ex);

      request.addError(request.resolveError(ex));
      request.setModel(model);

      return ViewResult.DEFAULT;
    }
  }
}
