package plum_demo.beans;

import java.util.Set;

import com.appslandia.common.base.CodeGroup;
import com.appslandia.common.cdi.CDISupplier;
import com.appslandia.common.cdi.Supplier;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.utils.Divisions;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Supplier(CodeGroup.class)
public class CodeGroupSupplierImpl implements CDISupplier<Set<Class<?>>> {

  @Override
  public Set<Class<?>> get() {
    return Set.of(Divisions.class);
  }
}
