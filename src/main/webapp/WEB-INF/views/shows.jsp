<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Showtimes"/>
<%@ include file="header.jspf" %>

<a class="back" href="${pageContext.request.contextPath}/user/movie?id=${movie.id}">← Change theater</a>
<div class="page-heading"><p class="eyebrow">CHOOSE A SHOW</p><h1><c:out value="${movie.title}"/></h1><p class="muted">Select your preferred date and time. All times are local cinema time.</p></div>
<c:if test="${empty shows}"><div class="empty">No upcoming showtimes available.</div></c:if>
<div class="list-grid"><c:forEach items="${shows}" var="sh"><div class="card show-card"><div><h3><c:out value="${sh.theater}"/> · <c:out value="${sh.screen}"/></h3><p><c:out value="${sh.start_time}"/></p><p class="muted">Ends <c:out value="${sh.end_time}"/></p></div><div><p class="price">₹<fmt:formatNumber value="${sh.price}" minFractionDigits="2" maxFractionDigits="2"/></p><a class="btn primary" href="${pageContext.request.contextPath}/user/seats?show=${sh.id}">Select seats</a></div></div></c:forEach></div>
<%@ include file="footer.jspf" %>
