package plum_demo.beans;

import com.appslandia.common.base.Language;
import com.appslandia.plum.base.ModuleConfig;
import com.appslandia.plum.base.ModuleConfigProvider;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.utils.Modules;

/**
 * 
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class ModuleConfigProviderImpl extends ModuleConfigProvider {

  @Override
  protected void init() throws Exception {
    // Admin Module
    registerModuleConfig(Modules.ADMIN, new ModuleConfig().registerLanguages(Language.EN_US));

    // API Module
    registerModuleConfig(Modules.API, new ModuleConfig().registerLanguages(Language.EN_US));

    // Cust Module
    registerModuleConfig(Modules.CUST, new ModuleConfig().registerLanguages(Language.VI_VN, Language.EN_US));

    // setFallbackModule(ModuleConfig.MODULE_NONE);
    setFallbackModule(Modules.CUST);
    super.init();
  }

}
