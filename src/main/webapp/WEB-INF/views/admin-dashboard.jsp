<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Admin dashboard"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><p class="eyebrow">ADMINISTRATION</p><h1>Dashboard</h1><p class="muted">Overview of the movie booking system.</p></div>
<div class="stats-grid">
<div class="card stat"><span>Registered users</span><strong>${stats.users}</strong><a href="${pageContext.request.contextPath}/admin/users">View users →</a></div>
<div class="card stat"><span>Active movies</span><strong>${stats.movies}</strong><a href="${pageContext.request.contextPath}/admin/movies">Manage movies →</a></div>
<div class="card stat"><span>Active theaters</span><strong>${stats.theaters}</strong><a href="${pageContext.request.contextPath}/admin/theaters">Manage theaters →</a></div>
<div class="card stat"><span>Upcoming shows</span><strong>${stats.shows}</strong><a href="${pageContext.request.contextPath}/admin/shows">Schedule shows →</a></div>
<div class="card stat"><span>Confirmed bookings</span><strong>${stats.bookings}</strong><a href="${pageContext.request.contextPath}/admin/bookings">View bookings →</a></div>
<div class="card stat"><span>Simulated revenue</span><strong>₹<fmt:formatNumber value="${stats.revenue}" minFractionDigits="2" maxFractionDigits="2"/></strong><a href="${pageContext.request.contextPath}/admin/bookings">Booking details →</a></div>
<div class="card stat"><span>Pending reviews</span><strong>${stats.reviews}</strong><a href="${pageContext.request.contextPath}/admin/reviews">Moderate reviews →</a></div>
</div>
<div class="card quick-guide"><h2>Set up your cinema</h2><div class="steps"><a href="${pageContext.request.contextPath}/admin/movies">Add movie</a><span>→</span><a href="${pageContext.request.contextPath}/admin/theaters">Add theater</a><span>→</span><a href="${pageContext.request.contextPath}/admin/screens">Add screen</a><span>→</span><a href="${pageContext.request.contextPath}/admin/shows">Schedule show</a></div></div>
<%@ include file="footer.jspf" %>
