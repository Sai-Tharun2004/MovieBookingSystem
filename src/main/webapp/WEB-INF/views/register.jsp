<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Create account"/>
<%@ include file="header.jspf" %>

<section class="auth-layout">
  <div class="auth-hero"><div class="hero-ticket"><span>YOUR NEXT ADVENTURE</span><div class="hero-art">✦</div><span>GOOD MOVIES. GREAT MEMORIES.</span></div><h1>Your seat is waiting.</h1><p>Join CineSeat to discover films and book your next cinema experience.</p></div>
  <div class="card auth-card"><h1>Create an account</h1><p class="muted">Already registered? <a href="${pageContext.request.contextPath}/login">Sign in</a>.</p>
    <form action="${pageContext.request.contextPath}/register" method="post" class="form-stack">
      <input type="hidden" name="csrf" value="${sessionScope.csrf}">
      <label>Full name<input name="name" required maxlength="100" autocomplete="name"></label>
      <label>Email<input type="email" name="email" required maxlength="120" autocomplete="email"></label>
      <label>Contact number<input type="tel" name="contact" required pattern="[0-9]{10}" maxlength="10" autocomplete="tel" placeholder="10 digits"></label>
      <label>Password<input type="password" name="password" required minlength="8" maxlength="128" autocomplete="new-password"></label>
      <label>Confirm password<input type="password" name="confirm" required minlength="8" maxlength="128" autocomplete="new-password"></label>
      <button class="btn primary full">Create account</button>
    </form>
  </div>
</section>
<%@ include file="footer.jspf" %>
