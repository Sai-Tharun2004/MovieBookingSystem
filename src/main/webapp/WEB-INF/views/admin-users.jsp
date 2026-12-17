<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Registered users"/>
<%@ include file="header.jspf" %>

<div class="page-heading"><h1>Registered users</h1><p class="muted">View customer details and their booking history.</p></div><div class="card table-card"><c:if test="${empty users}"><p class="muted">No users registered yet.</p></c:if><div class="table-scroll"><table><thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Contact</th><th>Bookings</th></tr></thead><tbody><c:forEach items="${users}" var="u"><tr><td>#${u.id}</td><td><strong><c:out value="${u.name}"/></strong></td><td><c:out value="${u.email}"/></td><td><c:out value="${u.contact}"/></td><td><a class="btn secondary small" href="${pageContext.request.contextPath}/admin/bookings?user=${u.id}">View bookings</a></td></tr></c:forEach></tbody></table></div></div>
<%@ include file="footer.jspf" %>
