<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Manage movies"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>Manage movies</h1><p class="muted">Add movies or update the existing catalog.</p></div>
<div class="admin-layout"><section class="card form-card"><h2><c:choose><c:when test="${not empty edit}">Edit movie</c:when><c:otherwise>Add movie</c:otherwise></c:choose></h2>
<form method="post" action="${pageContext.request.contextPath}/admin/movie-save" class="form-stack">
<input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="id" value="${empty edit ? 0 : edit.id}">
<label>Movie title<input name="title" required maxlength="150" value="<c:out value='${edit.title}'/>"></label>
<label>Genre<input name="genre" required maxlength="60" value="<c:out value='${edit.genre}'/>"></label>
<label>Language<input name="language" required maxlength="40" value="<c:out value='${edit.language}'/>"></label>
<label>Duration (minutes)<input type="number" name="duration" min="1" max="600" required value="<c:out value='${edit.duration}'/>"></label>
<label>Description<textarea name="description" required maxlength="2000" rows="4"><c:out value="${edit.description}"/></textarea></label>
<label>Poster URL (optional)<input type="url" name="poster" maxlength="1000" placeholder="https://..." value="<c:out value='${edit.posterUrl}'/>"></label>
<button class="btn primary full">Save movie</button><c:if test="${not empty edit}"><a class="btn secondary full" href="${pageContext.request.contextPath}/admin/movies">Cancel edit</a></c:if>
</form></section>
<section class="card table-card"><h2>Movie catalog</h2><c:if test="${empty movies}"><p class="muted">No movies yet. Add one using the form.</p></c:if>
<div class="table-scroll"><table><thead><tr><th>Movie</th><th>Details</th><th>Status</th><th>Actions</th></tr></thead><tbody>
<c:forEach items="${movies}" var="m"><tr><td><strong><c:out value="${m.title}"/></strong></td><td><c:out value="${m.genre}"/><br><c:out value="${m.language}"/> · ${m.duration} min</td><td><span class="status ${m.active?'positive':'negative'}">${m.active?'Active':'Hidden'}</span></td>
<td><div class="actions"><a class="btn secondary small" href="${pageContext.request.contextPath}/admin/movies?edit=${m.id}">Edit</a><form method="post" action="${pageContext.request.contextPath}/admin/movie-active"><input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="id" value="${m.id}"><input type="hidden" name="active" value="${not m.active}"><button class="btn secondary small">${m.active?'Hide':'Activate'}</button></form></div></td></tr></c:forEach>
</tbody></table></div></section></div>
<%@ include file="footer.jspf" %>
