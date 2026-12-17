<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Sign in"/>
<%@ include file="header.jspf" %>

<section class="auth-layout">
  <div class="auth-hero"><div class="hero-ticket"><span>ADMIT ONE</span><div class="hero-art">▶</div><span>THE BIG SCREEN AWAITS</span></div><h1>Make tonight<br> a movie night.</h1><p>Find your movie, choose your favorite seats, and get ready for the show.</p></div>
  <div class="card auth-card"><h1>Welcome back</h1><p class="muted">Sign in to continue to CineSeat.</p>
    <form action="${pageContext.request.contextPath}/login" method="post" class="form-stack">
      <input type="hidden" name="csrf" value="${sessionScope.csrf}">
      <label>Email address<input type="email" name="email" required maxlength="120" autocomplete="username" placeholder="you@example.com"></label>
      <label>Password<input type="password" name="password" required maxlength="128" autocomplete="current-password" placeholder="Enter your password"></label>
      <button class="btn primary full">Sign in</button>
    </form>
    <p class="auth-switch">New to CineSeat? <a href="${pageContext.request.contextPath}/register">Create an account</a></p>
  </div>
</section>
<%@ include file="footer.jspf" %>
