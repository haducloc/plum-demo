package plum_demo.oauth2;

import com.appslandia.plum.base.Controller;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.oauth2.OAuth2LoginController;
import com.appslandia.plum.oauth2.OAuth2Providers;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.CUST)
@Controller("google-auth")
public class CustGoogleAuthController extends OAuth2LoginController {

  @Override
  protected String getProvider() {
    return OAuth2Providers.PROVIDER_GOOGLE;
  }
}
