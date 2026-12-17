<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Manage shows"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>Schedule shows</h1><p class="muted">Assign a movie to a screen, start time and ticket price. Overlapping shows are prevented.</p></div>
<div class="admin-layout"><div class="card form-card"><h2>Add show</h2><form method="post" action="${pageContext.request.contextPath}/admin/show-add" class="form-stack"><input type="hidden" name="csrf" value="${sessionScope.csrf}">
<label>Movie<select name="movie" required><option value="">Choose movie</option><c:forEach items="${movies}" var="m"><option value="${m.id}"><c:out value="${m.title}"/> (${m.duration} min)</option></c:forEach></select></label>
<label>Screen<select name="screen" required><option value="">Choose screen</option><c:forEach items="${screens}" var="s"><c:if test="${s.active}"><option value="${s.id}"><c:out value="${s.theater}"/> · <c:out value="${s.name}"/></option></c:if></c:forEach></select></label>
<label>Start date and time<input type="datetime-local" name="start" required></label><label>Ticket price (₹)<input type="number" min="0.01" max="99999" step="0.01" name="price" required></label><button class="btn primary full">Schedule show</button></form></div>
<div class="card table-card"><h2>All shows</h2><c:if test="${empty shows}"><p class="muted">No shows scheduled yet.</p></c:if><div class="table-scroll"><table><thead><tr><th>Movie / Screen</th><th>Starts / Ends</th><th>Price</th><th>Status</th></tr></thead><tbody><c:forEach items="${shows}" var="s"><tr><td><strong><c:out value="${s.title}"/></strong><br><c:out value="${s.theater}"/> · <c:out value="${s.screen}"/></td><td><c:out value="${s.start_time}"/><br><small><c:out value="${s.end_time}"/></small></td><td>₹<fmt:formatNumber value="${s.price}" minFractionDigits="2" maxFractionDigits="2"/></td><td><span class="status ${s.upcoming?'positive':''}">${s.upcoming?'Upcoming':'Started / past'}</span></td></tr></c:forEach></tbody></table></div></div></div>
<%@ include file="footer.jspf" %>
