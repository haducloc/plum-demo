package plum_demo.oauth2;

import java.io.StringReader;
import java.net.http.HttpClient.Builder;
import java.util.Map;

import com.appslandia.common.base.DeployEnv;
import com.appslandia.common.json.JsonProcessor;
import com.appslandia.plum.oauth2.OAuth2Config;
import com.appslandia.plum.oauth2.OAuth2HttpException;
import com.appslandia.plum.oauth2.OAuth2Providers;
import com.appslandia.plum.oauth2.OAuth2UserInfo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class GoogleOAuth2Config extends OAuth2Config {

  @Inject
  protected JsonProcessor jsonProcessor;

  @Override
  public String getProvider() {
    return OAuth2Providers.PROVIDER_GOOGLE;
  }

  @Override
  protected Map<String, String> initAuthorizationParameters() {
    var deployEnv = DeployEnv.getCurrent();

    if (deployEnv.isProduction() || deployEnv.isStaging()) {
      return Map.of();
    }
    return Map.of("prompt", "consent");
  }

  @Override
  protected Map<String, String> initUserInfoParameters() {
    return Map.of();
  }

  @Override
  protected void initHttpClientBuilder(Builder builder) {
  }

  @Override
  public void configureTokenRequest(String module, Map<String, Object> params, Map<String, String> headers) {
    params.put("client_id", getClientId(module));
    params.put("client_secret", getClientSecret(module));
  }

  @Override
  public void configureUserInfoRequest(String module, String accessToken, Map<String, Object> params,
      Map<String, String> headers) {
    headers.put("Authorization", "Bearer " + accessToken);
  }

  @Override
  public OAuth2UserInfo parseUserInfo(String userInfo) {
    var profile = jsonProcessor.readAsMap(new StringReader(userInfo));

    // @formatter:off
    return new OAuth2UserInfo(
        profile.getStringReq("sub"),
        profile.getStringReq("email"),
        profile.getBoolOpt("email_verified"),
        profile.getString("given_name"),
        profile.getString("family_name"),
        profile.getString("name")
    );
    // @formatter:on  
  }

  @Override
  public boolean isAccessTokenInvalid(OAuth2HttpException httpException) {
    return httpException.getStatusCode() == 401;
  }
}
