<%@ taglib prefix="t" uri="http://www.appslandia.com/jstl/tags"%>
<%@ taglib prefix="fn" uri="http://www.appslandia.com/jstl/functions"%>

<!-- @variables
  page.title=${fn:res(ctx, "page.user_edit")}
  __layout=layout_admin
-->

<div class="row">
  <div class="col mb-4">

    <div class="card shadow-sm">
      <div class="card-body">

        <t:form action="edit" method="post" __userId="${model.userId}" clazz="row g-3">
          <t:csrfId />
          <t:formAction />

          <t:ifModelInvalid>
            <div class="col-12">
              <t:formErrors modelOnly="false" fieldOrder="username,password,dob,active,divisionId,roles,notes" role="alert" listClass="mb-0"
                clazz="alert alert-danger mb-0 p-2" />
            </div>
          </t:ifModelInvalid>

          <div class="col-md-6">
            <t:label path="username" labelKey="user.username" required="true" clazz="form-label" />
            <t:input path="username" required="${empty model.userId}" hasErrorFeedback="true" readonly="${not empty model.userId}" clazz="form-control" />
            <t:fieldError path="username" role="alert" />
          </div>

          <div class="col-md-6">
            <t:label path="password" labelKey="user.password" required="true" asDiv="${not empty model.userId}" clazz="form-label" />
            <t:if test="${empty model.userId}">
              <t:input path="password" type="password" required="true" hasErrorFeedback="true" clazz="form-control" />
            </t:if>
            <t:if test="${not empty model.userId}">
              <t:actionLink action="resetpwd" controller="user" labelKey="label.reset_password" clazz="link-secondary d-block" />
            </t:if>
            <t:fieldError path="password" role="alert" />
          </div>

          <div class="col-md-6">
            <t:label path="dob" labelKey="user.dob" clazz="form-label" />
            <t:input path="dob" type="date" hasErrorFeedback="true" clazz="form-control" />
            <t:fieldError path="dob" role="alert" />
          </div>

          <div class="col-md-6">
            <t:label path="active" labelKey="user.active" asDiv="true" clazz="form-label" />
            <t:choiceGroup path="active" type="checkbox" hasErrorFeedback="true" role="group" labelledby="lbl_active" clazz="form-choice-group">
              <div class="form-check">
                <t:choiceInput value="true" clazz="form-check-input" />
                <t:choiceLabel value="true" labelKey="user.active" clazz="form-check-label" />
              </div>
            </t:choiceGroup>
            <t:fieldError path="active" role="alert" />
          </div>

          <div class="col-md-6">
            <t:label path="divisionId" labelKey="user.division_id" required="true" clazz="form-label" />
            <t:select path="divisionId" items="${divisionDS}" required="true" hasErrorFeedback="true" clazz="form-select" />
            <t:fieldError path="divisionId" role="alert" />
          </div>

          <div class="col-md-6">
            <t:label path="roles" labelKey="user.roles" required="true" asDiv="true" clazz="form-label" />
            <t:choiceGroup path="roles" type="checkbox" multi="true" required="true" hasErrorFeedback="true" role="group" labelledby="lbl_roles"
              clazz="form-choice-group">

              <t:iterate items="${roleDS}" var="item">
                <div class="form-check form-check-inline">
                  <t:choiceInput value="${item.value}" clazz="form-check-input" />
                  <t:choiceLabel value="${item.value}" clazz="form-check-label">${fn:esc(item.displayName)}</t:choiceLabel>
                </div>
              </t:iterate>
            </t:choiceGroup>
            <t:fieldError path="roles" role="alert" />
          </div>

          <div class="col-12">
            <t:label path="notes" labelKey="user.notes" clazz="form-label" />
            <t:textarea path="notes" rows="5" hasErrorFeedback="true" clazz="form-control" />
            <t:fieldError path="notes" role="alert" />
          </div>

          <div class="col-12 d-flex gap-3">
            <t:button id="btnSave" type="button" labelKey="label.save" clazz="btn btn-primary form-action px-4" />
            <t:button id="btnRemove" type="button" labelKey="label.remove" data-action="remove" clazz="btn btn-danger form-action px-4"
              rendered="${not empty model.userId}" />
          </div>

        </t:form>

      </div>
    </div>

  </div>
</div>

<!-- @jsSection begin -->
<script type="text/javascript" nonce="${ctx.nonce}">
  document.addEventListener("DOMContentLoaded", function() {

    document.querySelectorAll("button.form-action").forEach(function(button) {
      button.addEventListener("click", function(event) {

        const actionValue = this.getAttribute("data-action");
        const formAction = this.form.querySelector("#__form_action");

        if (formAction) {
          formAction.value = actionValue || "";
        }
        this.form.submit();
      });
    });
  });
</script>
<!-- @jsSection end -->