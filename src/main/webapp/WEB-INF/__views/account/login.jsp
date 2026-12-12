<%@ taglib prefix="t" uri="http://www.appslandia.com/jstl/tags"%>
<%@ taglib prefix="fn" uri="http://www.appslandia.com/jstl/functions"%>

<!-- @variables
  page.title=${fn:res(ctx, "page.login_page")}
  __layout=layout_cust_login
-->

<div class="row justify-content-center">
  <div class="col-md-8 col-lg-4">

    <div class="bg-white shadow rounded px-3 py-5">

      <t:form action="login" controller="account" method="post" ____return_url="${param.__return_url}" ____reauthentication="${param.__reauthentication}"
        novalidate="true">
        <t:csrfId />

        <t:ifModelInvalid>
          <div class="mb-3">
            <t:formErrors modelOnly="false" fieldOrder="email,password" role="alert" listClass="mb-0" clazz="alert alert-danger mb-0 p-2" />
          </div>
        </t:ifModelInvalid>

        <div class="mb-3">
          <t:label path="email" labelKey="email_login_model.email" required="true" clazz="form-label" />
          <t:input path="email" type="email" required="true" hasErrorFeedback="true" clazz="form-control" />
          <t:fieldError path="email" role="alert" />
        </div>

        <div class="mb-3">
          <t:label path="password" labelKey="email_login_model.password" required="true" clazz="form-label" />
          <t:input path="password" type="password" required="true" hasErrorFeedback="true" clazz="form-control" />
          <t:fieldError path="password" role="alert" />
        </div>

        <div class="mb-3">
          <t:choiceGroup path="rememberMe" type="checkbox" clazz="form-choice-group">
            <div class="form-check">
              <t:choiceInput value="true" hasErrorFeedback="true" clazz="form-check-input" />
              <t:choiceLabel value="true" labelKey="email_login_model.remember_me" clazz="form-check-label" />
            </div>
          </t:choiceGroup>
          <t:fieldError path="rememberMe" role="alert" />
        </div>

        <div class="mb-3">
          <t:actionLink action="login" controller="googleAuth" ____return_url="${param.__return_url}" role="button" clazz="btn btn-secondary btn-sm px-4">Google Login</t:actionLink>
        </div>

        <t:button id="btnLogin" type="submit" labelKey="label.login" clazz="btn btn-primary" />
      </t:form>
    </div>
  </div>
</div>

<!-- @jsSection begin -->
<script type="text/javascript" nonce="${ctx.nonce}">
  document.addEventListener("DOMContentLoaded", function() {
    // TODO
  });
</script>
<!-- @jsSection end -->
