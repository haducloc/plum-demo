package plum_demo.entities;

import java.io.Serializable;

import com.appslandia.common.jpa.EntityBase;
import com.appslandia.common.validators.Email;
import com.appslandia.plum.oauth2.OAuth2Account;
import com.appslandia.plum.oauth2.OAuth2Providers;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author Loc Ha
 *
 */
@Entity
public class Account extends EntityBase implements OAuth2Account, Serializable {
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer accountId;

  @NotNull
  @Email
  private String email;

  @NotNull
  private String password;

  private String firstName;

  private String lastName;

  private String google_sub;

  private String facebook_sub;

  private boolean isActive;

  @Override
  public String getSubject(String provider) {
    if (OAuth2Providers.PROVIDER_GOOGLE.equals(provider)) {
      return google_sub;
    }
    if (OAuth2Providers.PROVIDER_FACEBOOK.equals(provider)) {
      return facebook_sub;
    }
    throw new IllegalArgumentException("Unsupported provider: " + provider);
  }

  @Override
  public Serializable getPk() {
    return this.accountId;
  }

  public Integer getAccountId() {
    return accountId;
  }

  public void setAccountId(Integer accountId) {
    this.accountId = accountId;
  }

  @Override
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getGoogle_sub() {
    return google_sub;
  }

  public void setGoogle_sub(String google_sub) {
    this.google_sub = google_sub;
  }

  public String getFacebook_sub() {
    return facebook_sub;
  }

  public void setFacebook_sub(String facebook_sub) {
    this.facebook_sub = facebook_sub;
  }

  public boolean isActive() {
    return isActive;
  }

  public void setActive(boolean isActive) {
    this.isActive = isActive;
  }
}
