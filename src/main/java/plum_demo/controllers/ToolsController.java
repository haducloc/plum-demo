package plum_demo.controllers;

import com.appslandia.plum.base.Action;
import com.appslandia.plum.base.ActionDescProvider;
import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.ControllerBase;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGet;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.results.ContentResult;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.ADMIN)
public class ToolsController extends ControllerBase {

  @Inject
  protected ActionDescProvider actionDescProvider;

  @HttpGet
  @Action("mvc-routes")
  public ActionResult getMvcRoutesDescription(HttpActionRequest request) throws Exception {
    return new ContentResult(actionDescProvider.getMvcRoutesDescription());
  }

  @HttpGet
  @Action("header-policies")
  public ActionResult getHeaderPolicyDescription(HttpActionRequest request) throws Exception {
    return new ContentResult(actionDescProvider.getHeaderPolicyDescription());
  }
}
