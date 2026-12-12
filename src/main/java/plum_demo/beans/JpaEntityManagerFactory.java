package plum_demo.beans;

import com.appslandia.common.jpa.JpaEntityManager;
import com.appslandia.common.jpa.JpaEntityManagerImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class JpaEntityManagerFactory {

  @PersistenceContext(unitName = "AppPU")
  protected EntityManager em;

  @Produces
  @Dependent
  public JpaEntityManager createEntityManager() {
    return new JpaEntityManagerImpl(em);
  }
}