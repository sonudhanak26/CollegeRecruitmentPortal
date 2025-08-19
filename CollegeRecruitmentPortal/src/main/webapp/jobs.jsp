<%@ include file="header.jspf" %>
<h3>Jobs</h3>
<c:choose>
  <c:when test="${empty jobs}">
    <p>No jobs yet.</p>
  </c:when>
  <c:otherwise>
    <table role="grid">
      <thead><tr><th>Title</th><th>Company</th><th>Location</th><th></th></tr></thead>
      <tbody>
        <c:forEach var="j" items="${jobs}">
          <tr>
            <td>${j.title}</td>
            <td>${j.company}</td>
            <td>${j.location}</td>
            <td><a href="student/applyForm.jsp?jobId=${j.id}">View</a></td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </c:otherwise>
</c:choose>
<%@ include file="footer.jspf" %>
