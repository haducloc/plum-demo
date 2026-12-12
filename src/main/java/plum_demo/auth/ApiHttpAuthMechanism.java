package plum_demo.auth;

import com.appslandia.plum.base.JwtHttpAuthMechanism;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class ApiHttpAuthMechanism extends JwtHttpAuthMechanism {

  @Override
  public String getModule() {
    return Modules.API;
  }
}
