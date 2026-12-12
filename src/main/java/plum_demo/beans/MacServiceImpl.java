package plum_demo.beans;

import com.appslandia.common.crypto.kms.KmsMacService;
import com.appslandia.common.crypto.kms.SecretKeyManager;
import com.appslandia.common.json.JsonProcessor;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class MacServiceImpl extends KmsMacService {

  @Inject
  protected JsonProcessor jsonProcessor;

  @Inject
  protected SecretKeyManager secretKeyManager;

  @Override
  protected JsonProcessor getJsonProcessor() {
    return jsonProcessor;
  }

  @Override
  protected SecretKeyManager getSecretKeyManager() {
    return secretKeyManager;
  }
}
