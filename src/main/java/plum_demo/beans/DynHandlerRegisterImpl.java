package plum_demo.beans;

import java.util.Set;

import com.appslandia.plum.base.DynHandlerRegister;
import com.appslandia.plum.base.ModuleConfigProvider;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import plum_demo.utils.UserUtils;

/**
 * This is NOT CDI bean
 * 
 * @author Loc Ha
 *
 */
public class DynHandlerRegisterImpl extends DynHandlerRegister {

  @Override
  protected ModuleConfigProvider getModuleConfigProvider() {
    return new ModuleConfigProviderImpl();
  }

  @Override
  protected String getSupportedViews() {
    return "*.jsp, *.xhtml";
  }

  @Override
  public void initServletContext(ServletContext ctx, Set<Class<?>> controllers) throws ServletException {
    super.initServletContext(ctx, controllers);

    // register more...
    ctx.declareRoles(UserUtils.ROLE_ADMIN, UserUtils.ROLE_MANAGER);
  }
}
