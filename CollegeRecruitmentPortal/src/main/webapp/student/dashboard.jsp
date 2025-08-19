<%@ include file="../header.jspf" %>
<c:if test="${empty sessionScope.user || sessionScope.user.role != 'STUDENT'}">
  <c:redirect url="../login.jsp"/>
</c:if>
<h3>Student Dashboard</h3>
<p><a href="../jobs">Browse Jobs</a></p>
<c:if test="${param.applied == '1'}"><article class="secondary">Applied successfully!</article></c:if>
<%@ include file="../footer.jspf" %>
