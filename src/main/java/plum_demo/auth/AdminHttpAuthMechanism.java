package plum_demo.auth;

import com.appslandia.plum.base.FormHttpAuthMechanism;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.AutoApplySession;
import jakarta.security.enterprise.authentication.mechanism.http.RememberMe;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@AutoApplySession

//@formatter:off
@RememberMe(
  isRememberMeExpression = "#{self.isRememberMe(httpMessageContext)}",
  cookieName = "#{self.getRemMeCookieName()}",
  cookieMaxAgeSecondsExpression = "#{self.getRemMeCookieAge()}",
  cookieSecureOnlyExpression="#{self.isRemMeCookieSecure()}",
  cookieHttpOnlyExpression="#{self.isRemMeCookieHttpOnly()}"
)
//@formatter:on
public class AdminHttpAuthMechanism extends FormHttpAuthMechanism {

  @Override
  public String getModule() {
    return Modules.ADMIN;
  }
}
