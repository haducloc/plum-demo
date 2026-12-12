package plum_demo.controllers;

import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.ControllerBase;
import com.appslandia.plum.base.EnableCompress;
import com.appslandia.plum.base.Home;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGet;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.results.ViewResult;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Home
@Module(Modules.CUST)
public class MainController extends ControllerBase {

  @HttpGet
  @EnableCompress
  public ActionResult index(HttpActionRequest request) throws Exception {
    return ViewResult.DEFAULT;
  }
}
