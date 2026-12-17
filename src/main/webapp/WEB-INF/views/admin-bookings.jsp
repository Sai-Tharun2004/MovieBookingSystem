<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="All bookings"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>Customer bookings</h1><p class="muted">Monitor all confirmed and cancelled transactions.</p><c:if test="${not empty param.user}"><a class="btn secondary small" href="${pageContext.request.contextPath}/admin/bookings">Show all users</a></c:if></div>
<div class="card table-card"><c:if test="${empty bookings}"><p class="muted">No bookings found.</p></c:if><div class="table-scroll"><table><thead><tr><th>ID / Customer</th><th>Movie / Theater</th><th>Showtime</th><th>Seats</th><th>Total</th><th>Status</th></tr></thead><tbody><c:forEach items="${bookings}" var="b"><tr><td><strong>#${b.id} · <c:out value="${b.customer}"/></strong><br><small><c:out value="${b.email}"/></small></td><td><strong><c:out value="${b.title}"/></strong><br><c:out value="${b.theater}"/> · <c:out value="${b.screen}"/></td><td><c:out value="${b.start_time}"/></td><td><c:out value="${b.seat_labels}"/></td><td>₹<fmt:formatNumber value="${b.total}" minFractionDigits="2" maxFractionDigits="2"/></td><td><span class="status ${b.status eq 'CONFIRMED'?'positive':'negative'}"><c:out value="${b.status}"/></span></td></tr></c:forEach></tbody></table></div></div>
<%@ include file="footer.jspf" %>
