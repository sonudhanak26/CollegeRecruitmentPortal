<%@ include file="header.jspf" %>
<h3>Register</h3>
<c:if test="${not empty error}"><article class="contrast">${error}</article></c:if>
<form method="post" action="register">
  <label>Name <input type="text" name="name" required /></label>
  <label>Email <input type="email" name="email" required /></label>
  <label>Password <input type="password" name="password" required /></label>
  <label>Role
    <select name="role">
      <option value="STUDENT">Student</option>
      <option value="ADMIN">Admin</option>
    </select>
  </label>
  <button type="submit">Register</button>
</form>
<%@ include file="footer.jspf" %>
