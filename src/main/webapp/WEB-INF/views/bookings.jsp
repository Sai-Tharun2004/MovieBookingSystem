<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My bookings"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>My bookings</h1><p class="muted">View tickets, cancel upcoming shows, and review completed screenings.</p></div>
<c:if test="${empty bookings}"><div class="empty"><p>You haven't booked a movie yet.</p><a class="btn primary" href="${pageContext.request.contextPath}/user/movies">Explore movies</a></div></c:if>
<div class="list-grid"><c:forEach items="${bookings}" var="b"><article class="card booking-card"><div class="booking-main"><div><span class="status ${b.status eq 'CONFIRMED' ? 'positive':'negative'}"><c:out value="${b.status}"/></span><h2><c:out value="${b.title}"/></h2><p><c:out value="${b.theater}"/> · <c:out value="${b.screen}"/></p><p class="muted"><c:out value="${b.start_time}"/> · Seats <c:out value="${b.seat_labels}"/></p></div><div class="booking-price"><span class="muted">Booking #${b.id}</span><p class="price">₹<fmt:formatNumber value="${b.total}" minFractionDigits="2" maxFractionDigits="2"/></p></div></div>
<div class="actions"><a class="btn secondary small" href="${pageContext.request.contextPath}/user/ticket?id=${b.id}">View ticket</a>
<c:if test="${b.cancellable}"><form method="post" action="${pageContext.request.contextPath}/user/cancel" data-confirm="Cancel this booking and release its seats?"><input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="id" value="${b.id}"><button class="btn danger small">Cancel booking</button></form></c:if>
<c:if test="${b.reviewable}"><a class="btn primary small" href="${pageContext.request.contextPath}/user/review?id=${b.id}">Write review</a></c:if>
<c:if test="${not empty b.review_id}"><span class="status"><c:out value="${b.review_status}"/> review · ${b.rating}/5</span></c:if></div></article></c:forEach></div>
<%@ include file="footer.jspf" %>
