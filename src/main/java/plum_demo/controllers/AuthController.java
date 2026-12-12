package plum_demo.controllers;

import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.Authorize;
import com.appslandia.plum.base.EnableCompress;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGetPost;
import com.appslandia.plum.base.LoginControllerBase;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.results.RedirectResult;
import com.appslandia.plum.results.ViewResult;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.servlet.http.HttpServletResponse;
import plum_demo.models.AuthLoginModel;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.ADMIN)
public class AuthController extends LoginControllerBase<AuthLoginModel> {

  @Override
  protected AuthLoginModel createLoginModel() {
    return new AuthLoginModel();
  }

  @Override
  protected ActionResult redirectAfterLogin() {
    return new RedirectResult("index", "user");
  }

  @Override
  protected ActionResult redirectAfterLogout() {
    return new RedirectResult("index", "user");
  }

  @Authorize(reauth = true)
  @HttpGetPost
  @EnableCompress
  public ActionResult changepwd(HttpActionRequest request, HttpServletResponse response) throws Exception {
    return ViewResult.DEFAULT;
  }
}
