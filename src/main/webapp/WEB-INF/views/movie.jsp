<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Movie details"/>
<%@ include file="header.jspf" %>

<a class="back" href="${pageContext.request.contextPath}/user/movies">← Back to movies</a>
<div class="movie-detail card"><div class="poster"><c:choose><c:when test="${not empty movie.posterUrl}"><img src="<c:out value='${movie.posterUrl}'/>" alt="Movie poster" loading="lazy" onerror="this.hidden=true"></c:when><c:otherwise><span class="poster-symbol">✳</span></c:otherwise></c:choose><div class="poster-title"><c:out value="${movie.title}"/></div></div><div><p class="eyebrow">MOVIE DETAILS</p><h1><c:out value="${movie.title}"/></h1><p class="movie-meta"><c:out value="${movie.genre}"/> · <c:out value="${movie.language}"/> · ${movie.duration} minutes</p><p><c:out value="${movie.description}"/></p></div></div>
<section class="section-heading"><div><h2>Choose a theater</h2><p class="muted">Theaters with upcoming shows for this film.</p></div></section>
<c:if test="${empty theaters}"><div class="empty">No upcoming shows for this movie yet.</div></c:if>
<div class="list-grid"><c:forEach items="${theaters}" var="t"><div class="card list-item"><div><h3><c:out value="${t.name}"/></h3><p class="muted"><c:out value="${t.location}"/></p></div><a class="btn primary" href="${pageContext.request.contextPath}/user/shows?movie=${movie.id}&amp;theater=${t.id}">Showtimes →</a></div></c:forEach></div>
<section class="section-heading"><h2>Audience reviews</h2></section>
<c:if test="${empty reviews}"><div class="empty">No approved reviews yet.</div></c:if>
<div class="list-grid"><c:forEach items="${reviews}" var="r"><article class="card"><span class="rating">★ ${r.rating}/5</span><h3><c:out value="${r.name}"/></h3><p><c:out value="${r.comment}"/></p></article></c:forEach></div>
<%@ include file="footer.jspf" %>
