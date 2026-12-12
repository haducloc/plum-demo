// Licensed under the MIT License.
// See LICENSE file in the project root for details.

package plum_demo.oauth2;

import com.appslandia.common.crypto.DelegatingMacSigner;
import com.appslandia.common.crypto.MacService;
import com.appslandia.common.crypto.Signer;
import com.appslandia.plum.oauth2.OAuth2StateHandler;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Alternative
@Priority(Interceptor.Priority.APPLICATION)
public class OAuth2StateHandlerImpl extends OAuth2StateHandler {

  @Inject
  protected MacService macService;

  @Override
  protected Signer getIntegritySigner(String module, String purpose) {
    var family = module + "_" + purpose + "_integrity";
    return new DelegatingMacSigner(family, macService);
  }
}
