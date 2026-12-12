<%@ page language="java" contentType="text/html; charset=utf-8" session="false" trimDirectiveWhitespaces="true" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" uri="http://www.appslandia.com/jstl/tags"%>
<%@ taglib prefix="fn" uri="http://www.appslandia.com/jstl/functions"%>
<!DOCTYPE html>
<html lang="${ctx.language.id}">
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1" />
<meta name="description" content="Appslandia MVC Framework" />
<meta name="author" content="Loc Ha" />
<title>${fn:res(ctx, "page.login_page")}</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
  integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous" />
<link href="${ctx.contextPath}/static/css/app.css" rel="stylesheet" />

</head>
<body>

  <nav class="navbar navbar-expand-md navbar-dark bg-dark mb-4">
    <div class="container-fluid">
      <t:actionLink action="index" controller="admin" labelKey="app.name" clazz="navbar-brand" />
    </div>
  </nav>

  <main>
    <div class="container my-4">
      <div class="row text-center py-5">
        <h1 class="fs-3 mb-0">${fn:res(ctx, "page.login_page")}</h1>
      </div>

      <t:if test="${not empty __messages}">
        <div class="row">
          <div class="col mb-1">
            <t:messages value="${__messages}" role="alert" type="error" clazz="alert alert-danger mb-3 p-2" listClass="mb-0" />
            <t:messages value="${__messages}" role="alert" type="warn" clazz="alert alert-warning mb-3 p-2" listClass="mb-0" />
            <t:messages value="${__messages}" role="status" type="notice" clazz="alert alert-secondary mb-3 p-2" listClass="mb-0" />
            <t:messages value="${__messages}" role="status" type="info" clazz="alert alert-info mb-3 p-2" listClass="mb-0" />
          </div>
        </div>
      </t:if>

      <!-- @doBody begin -->
      <%@ include file="login_inc.jsp" %>
      <!-- @doBody end -->
    </div>
  </main>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
    integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <script src="${ctx.contextPath}/static/js/app.js"></script>

<!-- @jsSection begin -->
<script type="text/javascript" nonce="${ctx.nonce}">
  document.addEventListener("DOMContentLoaded", function() {
    // TODO
  });
</script>
<!-- @jsSection end -->
</body>
</html>