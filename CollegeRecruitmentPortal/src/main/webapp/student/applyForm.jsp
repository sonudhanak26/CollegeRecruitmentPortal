<%@ include file="../header.jspf" %>
<c:if test="${empty sessionScope.user || sessionScope.user.role != 'STUDENT'}">
  <c:redirect url="../login.jsp"/>
</c:if>
<%
  String jobId = request.getParameter("jobId");
%>
<h3>Apply to Job</h3>
<form method="post" action="../student/apply">
  <input type="hidden" name="jobId" value="<%= jobId %>"/>
  <p>Confirm apply to Job ID: <%= jobId %></p>
  <button type="submit">Apply</button>
</form>
<%@ include file="../footer.jspf" %>
