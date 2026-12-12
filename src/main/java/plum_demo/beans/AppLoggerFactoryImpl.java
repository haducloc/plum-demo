// Licensed under the MIT License.
// See LICENSE file in the project root for details.

package plum_demo.beans;

import com.appslandia.plum.base.AccessLog;
import com.appslandia.plum.base.AppLogger;
import com.appslandia.plum.base.Log4jAppLogger;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.spi.InjectionPoint;
import jakarta.interceptor.Interceptor;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class AppLoggerFactoryImpl {

  @Produces
  @Alternative
  @Priority(Interceptor.Priority.APPLICATION)
  public AppLogger produce(InjectionPoint ip) {
    return new Log4jAppLogger(ip.getMember().getDeclaringClass());
  }

  public void dispose(@Disposes AppLogger impl) {
  }

  @Produces
  @AccessLog
  @Alternative
  @Priority(Interceptor.Priority.APPLICATION)
  public AppLogger produceAccessLog() {
    return new Log4jAppLogger(AccessLog.class);
  }

  public void disposeAccessLog(@Disposes @AccessLog AppLogger impl) {
  }
}
