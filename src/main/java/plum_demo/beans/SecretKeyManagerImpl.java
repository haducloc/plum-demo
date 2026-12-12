package plum_demo.beans;

import java.time.Duration;
import java.util.ArrayList;

import com.appslandia.common.cdi.CDIFactory;
import com.appslandia.common.crypto.AesGcmMemoryDataProtector;
import com.appslandia.common.crypto.kms.DefaultSecretKeyManager;
import com.appslandia.common.crypto.kms.KeyFamilyConfig;
import com.appslandia.common.crypto.kms.KeyPurpose;
import com.appslandia.common.crypto.kms.MemSecretKeyRepository;
import com.appslandia.common.crypto.kms.MemoryKeyProtection;
import com.appslandia.common.crypto.kms.SecretKeyManager;
import com.appslandia.common.crypto.kms.SecretKeySpec;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;

/**
 * 
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class SecretKeyManagerImpl implements CDIFactory<SecretKeyManager> {

  @Produces
  @ApplicationScoped
  @Override
  public SecretKeyManager produce() {
    var familys = new ArrayList<KeyFamilyConfig>();

    // remember_me
    familys.add(new KeyFamilyConfig("admin_remember_me_integrity", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofDays(30), new SecretKeySpec(32, "HmacSHA256"), true));

    familys.add(new KeyFamilyConfig("cust_remember_me_integrity", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofDays(30), new SecretKeySpec(32, "HmacSHA256"), true));

    // oauth2
    familys.add(new KeyFamilyConfig("admin_oauth2_integrity", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofMinutes(15), new SecretKeySpec(32, "HmacSHA256"), true));

    familys.add(new KeyFamilyConfig("cust_oauth2_integrity", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofMinutes(15), new SecretKeySpec(32, "HmacSHA256"), true));

    // code_login
    familys.add(new KeyFamilyConfig("admin_code_login_code", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofMinutes(30), new SecretKeySpec(32, "HmacSHA256"), true));

    familys.add(new KeyFamilyConfig("admin_code_login_integrity", KeyPurpose.MAC, 10, Duration.ofDays(60),
        Duration.ofMinutes(30), new SecretKeySpec(32, "HmacSHA256"), true));

    var repository = new MemSecretKeyRepository();

    var impl = new DefaultSecretKeyManager(repository, familys, MemoryKeyProtection.WRAPPED,
        new AesGcmMemoryDataProtector());

    return impl;
  }

  @Override
  public void dispose(@Disposes SecretKeyManager impl) {
  }
}
