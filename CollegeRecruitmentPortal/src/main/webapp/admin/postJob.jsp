<%@ include file="../header.jspf" %>
<c:if test="${empty sessionScope.user || sessionScope.user.role != 'ADMIN'}">
  <c:redirect url="../login.jsp"/>
</c:if>
<h3>Post Job</h3>
<form method="post" action="../admin/post-job">
  <label>Title <input type="text" name="title" required /></label>
  <label>Company <input type="text" name="company" required /></label>
  <label>Location <input type="text" name="location" required /></label>
  <label>Description <textarea name="description" required></textarea></label>
  <button type="submit">Post</button>
</form>
<%@ include file="../footer.jspf" %>
