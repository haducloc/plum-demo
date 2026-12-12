package plum_demo.models;

import com.appslandia.plum.models.LoginModelSupport;

import jakarta.validation.constraints.NotNull;

/**
 *
 * @author Loc Ha
 *
 */
public class AuthLoginModel implements LoginModelSupport {

  @NotNull
  private String username;

  @NotNull
  private String password;

  private boolean rememberMe;

  public String getUsername() {
    return this.username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return this.password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public boolean isRememberMe() {
    return this.rememberMe;
  }

  public void setRememberMe(boolean rememberMe) {
    this.rememberMe = rememberMe;
  }

  @Override
  public String getLoginId() {
    return getUsername();
  }

  @Override
  public void setLoginId(String loginId) {
    setUsername(loginId);
  }
}
