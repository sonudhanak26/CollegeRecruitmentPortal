<%@ include file="../header.jspf" %>
<c:if test="${empty sessionScope.user || sessionScope.user.role != 'ADMIN'}">
  <c:redirect url="../login.jsp"/>
</c:if>
<h3>Admin Dashboard</h3>
<p><a href="postJob.jsp">Post a new Job</a></p>
<p><a href="../jobs">View Jobs</a></p>
<c:if test="${param.msg == 'posted'}"><article class="secondary">Job posted!</article></c:if>
<%@ include file="../footer.jspf" %>
