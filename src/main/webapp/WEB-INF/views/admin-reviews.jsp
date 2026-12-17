<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Review moderation"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>Review moderation</h1><p class="muted">Approve customer reviews to publish them on the movie details page, or reject them.</p></div>
<c:if test="${empty reviews}"><div class="empty">No reviews submitted yet.</div></c:if>
<div class="list-grid"><c:forEach items="${reviews}" var="r"><article class="card"><div class="review-heading"><div><span class="rating">★ ${r.rating}/5</span><h3><c:out value="${r.title}"/></h3><p class="muted"><c:out value="${r.customer}"/> · <c:out value="${r.created_at}"/></p></div><span class="status ${r.status eq 'APPROVED'?'positive':(r.status eq 'REJECTED'?'negative':'')}"><c:out value="${r.status}"/></span></div><p><c:out value="${r.comment}"/></p>
<form method="post" action="${pageContext.request.contextPath}/admin/review-status" class="actions"><input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="id" value="${r.id}"><c:if test="${r.status ne 'APPROVED'}"><button class="btn primary small" name="status" value="APPROVED">Approve</button></c:if><c:if test="${r.status ne 'REJECTED'}"><button class="btn danger small" name="status" value="REJECTED">Reject</button></c:if></form></article></c:forEach></div>
<%@ include file="footer.jspf" %>
