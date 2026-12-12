<%@ taglib prefix="t" uri="http://www.appslandia.com/jstl/tags"%>
<%@ taglib prefix="fn" uri="http://www.appslandia.com/jstl/functions"%>

<!-- @variables
  page.title=${fn:res(ctx, "page.account_edit")}
  __layout=layout_cust
-->

<div class="row">
  <div class="col mb-4">

    <div class="card shadow-sm">
      <div class="card-body">

        <t:form action="register" method="post" clazz="row g-3">
          <t:csrfId />
          <t:formAction />

          <t:ifModelInvalid>
            <div class="col-12">
              <t:formErrors modelOnly="false" fieldOrder="email,password,firstName,lastName" role="alert" listClass="mb-0"
                clazz="alert alert-danger mb-0 p-2" />
            </div>
          </t:ifModelInvalid>

          <div class="col-md-6">
            <t:label path="email" labelKey="account.email" required="true" clazz="form-label" />
            <t:input path="email" type="email" required="true" readonly="true" clazz="form-control" />
          </div>

          <div class="col-md-6">
            <t:label path="password" labelKey="account.password" required="true" clazz="form-label" />
            <t:input path="password" type="password" required="true" clazz="form-control" />
          </div>

          <div class="col-md-6">
            <t:label path="firstName" labelKey="account.firstName" required="true" clazz="form-label" />
            <t:input path="firstName" required="true" clazz="form-control" />
          </div>

          <div class="col-md-6">
            <t:label path="lastName" labelKey="account.lastName" required="true" clazz="form-label" />
            <t:input path="lastName" required="true" clazz="form-control" />
          </div>

          <div class="col-12 d-flex gap-3">
            <t:button id="btnSave" type="submit" labelKey="label.save" clazz="btn btn-primary form-action px-4" />
          </div>

        </t:form>

      </div>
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