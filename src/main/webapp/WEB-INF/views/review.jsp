<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Review movie"/>
<%@ include file="header.jspf" %>

<a class="back" href="${pageContext.request.contextPath}/user/bookings">← My bookings</a><div class="card narrow"><h1>Review <c:out value="${booking.title}"/></h1><p class="muted">Share your experience. Your review will appear after admin approval.</p><form action="${pageContext.request.contextPath}/user/review" method="post" class="form-stack"><input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="id" value="${booking.id}"><label>Rating<select required name="rating"><option value="">Choose a rating</option><option value="5">★★★★★ — Excellent</option><option value="4">★★★★ — Good</option><option value="3">★★★ — Average</option><option value="2">★★ — Fair</option><option value="1">★ — Poor</option></select></label><label>Review<textarea required name="comment" rows="5" maxlength="1000" placeholder="What did you think of the movie?"></textarea></label><button class="btn primary">Submit review</button></form></div>
<%@ include file="footer.jspf" %>
