<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Movies"/>
<%@ include file="header.jspf" %>

<section class="cinema-hero"><div><p class="eyebrow">NOW SHOWING</p><h1>Find your next favorite film.</h1><p>Browse available movies and find a screening near you.</p></div><div class="clapper" aria-hidden="true">▷</div></section>
<section class="section-heading"><div><h2>Explore movies</h2><p class="muted">Choose a movie to explore theaters and showtimes.</p></div>
<form class="search" method="get" action="${pageContext.request.contextPath}/user/movies"><input aria-label="Search movies" name="q" placeholder="Title, genre or language" value="<c:out value='${param.q}'/>"><button class="btn secondary">Search</button></form></section>
<c:if test="${empty movies}"><div class="empty">No movies found. Check again later or try another search.</div></c:if>
<div class="movie-grid"><c:forEach items="${movies}" var="movie"><article class="movie-card"><div class="poster"><c:choose><c:when test="${not empty movie.posterUrl}"><img src="<c:out value='${movie.posterUrl}'/>" alt="Movie poster" loading="lazy" onerror="this.hidden=true"></c:when><c:otherwise><span class="poster-symbol">✳</span></c:otherwise></c:choose><div class="poster-title"><c:out value="${movie.title}"/></div></div>
<div class="movie-card-body"><h3><c:out value="${movie.title}"/></h3><p class="movie-meta"><c:out value="${movie.genre}"/> · <c:out value="${movie.language}"/> · ${movie.duration} min</p><p class="movie-description"><c:out value="${movie.description}"/></p>
<a class="btn primary full" href="${pageContext.request.contextPath}/user/movie?id=${movie.id}">View theaters</a></div></article></c:forEach></div>
<%@ include file="footer.jspf" %>
