package plum_demo.controllers;

import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.Authorize;
import com.appslandia.plum.base.EnableCompress;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGetPost;
import com.appslandia.plum.base.LoginControllerBase;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.models.EmailLoginModel;
import com.appslandia.plum.results.RedirectResult;
import com.appslandia.plum.results.ViewResult;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.servlet.http.HttpServletResponse;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.CUST)
public class AccountController extends LoginControllerBase<EmailLoginModel> {

  @Override
  protected EmailLoginModel createLoginModel() {
    return new EmailLoginModel();
  }

  @Override
  protected ActionResult redirectAfterLogin() {
    return new RedirectResult("index", "main");
  }

  @Override
  protected ActionResult redirectAfterLogout() {
    return new RedirectResult("index", "main");
  }

  @Authorize
  @HttpGetPost
  @EnableCompress
  public ActionResult profile(HttpActionRequest request, HttpServletResponse response) throws Exception {
    return ViewResult.DEFAULT;
  }
}
