<%@ taglib prefix="t" uri="http://www.appslandia.com/jstl/tags"%>
<%@ taglib prefix="fn" uri="http://www.appslandia.com/jstl/functions"%>

<!-- @variables
  page.title=Accounts
  __layout=layout_admin
-->

<div class="row">
	<div class="col mb-4">

		<div class="table-responsive">
			<table
				class="table table-sm table-bordered table-striped table-hover mb-0">
				<thead>
					<tr>
						<th scope="col">AccountId</th>
						<th scope="col">FirstName</th>
						<th scope="col">LastName</th>
						<th scope="col">Email</th>
						<th scope="col">GoogleSub</th>
						<th scope="col">FacebookSub</th>
					</tr>
				</thead>

				<tbody>
					<t:iterate items="${accounts}" var="item">
						<tr>
							<td>${fn:esc(item.accountId)}</td>
							<td>${fn:esc(item.firstName)}</td>
							<td>${fn:esc(item.lastName)}</td>
							<td>${fn:esc(item.email)}</td>
							<td>${fn:esc(item.google_sub)}</td>
							<td>${fn:esc(item.facebook_sub)}</td>
						</tr>
					</t:iterate>
				</tbody>

			</table>
		</div>

	</div>
</div>

<!-- CSP nonce not being used -->
