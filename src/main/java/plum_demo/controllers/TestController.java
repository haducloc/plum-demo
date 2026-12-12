package plum_demo.controllers;

import java.util.ArrayList;
import java.util.List;

import com.appslandia.common.utils.ValueUtils;
import com.appslandia.plum.base.ActionResult;
import com.appslandia.plum.base.BindField;
import com.appslandia.plum.base.ControllerBase;
import com.appslandia.plum.base.EnableAsync;
import com.appslandia.plum.base.EnableCompress;
import com.appslandia.plum.base.EnableEtag;
import com.appslandia.plum.base.HttpActionRequest;
import com.appslandia.plum.base.HttpGet;
import com.appslandia.plum.base.Module;
import com.appslandia.plum.results.ViewResult;

import jakarta.enterprise.context.ApplicationScoped;
import plum_demo.entities.Account;
import plum_demo.utils.Modules;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
@Module(Modules.ADMIN)
public class TestController extends ControllerBase {

  // JSON + No ASYNC

  @HttpGet
  public List<Account> getAccounts(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableCompress
  public List<Account> getAccountsCompress(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableEtag
  public List<Account> getAccountsEtag(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableEtag
  @EnableCompress
  public List<Account> getAccountsEtagCompress(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  // JSON + ASYNC

  @HttpGet
  @EnableAsync
  public List<Account> getAccountsAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableCompress
  @EnableAsync
  public List<Account> getAccountsCompressAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableEtag
  @EnableAsync
  public List<Account> getAccountsEtagAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    return generateAccounts(count);
  }

  @HttpGet
  @EnableEtag
  @EnableCompress
  @EnableAsync
  public List<Account> getAccountsEtagCompressAsync(HttpActionRequest request,
      @BindField(defaultValue = "1000") int count) throws Exception {
    return generateAccounts(count);
  }

  // View + No ASYNC

  @HttpGet
  public ActionResult viewAccounts(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableCompress
  public ActionResult viewAccountsCompress(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableEtag
  public ActionResult viewAccountsEtag(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableEtag
  @EnableCompress
  public ActionResult viewAccountsEtagCompress(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  // View + ASYNC

  @HttpGet
  @EnableAsync(dispatchToView = true)
  public ActionResult viewAccountsAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableCompress
  @EnableAsync(dispatchToView = true)
  public ActionResult viewAccountsCompressAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableEtag
  @EnableAsync(dispatchToView = true)
  public ActionResult viewAccountsEtagAsync(HttpActionRequest request, @BindField(defaultValue = "1000") int count)
      throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  @HttpGet
  @EnableEtag
  @EnableCompress
  @EnableAsync(dispatchToView = true)
  public ActionResult viewAccountsEtagCompressAsync(HttpActionRequest request,
      @BindField(defaultValue = "1000") int count) throws Exception {
    request.setAttribute("accounts", generateAccounts(count));
    return new ViewResult("/test/accounts");
  }

  // Helpers

  protected List<Account> generateAccounts(int count) throws Exception {
    count = ValueUtils.valueOrMin(count, 1);
    var list = new ArrayList<Account>(count);

    for (int i = 0; i < count; i++) {
      var account = new Account();

      account.setAccountId(i);
      account.setFirstName("Loc" + i);
      account.setLastName("Ha");
      account.setEmail("locha" + i + "@gmail.com");
      account.setGoogle_sub("googleid" + i);
      account.setFacebook_sub("facebookid" + i);

      list.add(account);
    }
    return list;
  }
}
