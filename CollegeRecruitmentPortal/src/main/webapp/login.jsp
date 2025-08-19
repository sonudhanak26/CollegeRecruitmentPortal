<%@ include file="header.jspf" %>
<h3>Login</h3>
<c:if test="${not empty param.msg && param.msg == 'registered'}">
  <article class="secondary">Registration successful. Please login.</article>
</c:if>
<c:if test="${not empty param.msg && param.msg == 'logout'}">
  <article class="secondary">Logged out.</article>
</c:if>
<c:if test="${not empty error}">
  <article class="contrast">${error}</article>
</c:if>
<form method="post" action="login">
  <label>Email <input type="email" name="email" required /></label>
  <label>Password <input type="password" name="password" required /></label>
  <button type="submit">Login</button>
</form>
<%@ include file="footer.jspf" %>
