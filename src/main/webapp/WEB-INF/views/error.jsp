<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Something went wrong"/>
<%@ include file="header.jspf" %>

<div class="card narrow"><h1>Something went wrong</h1><p><c:out value="${message}"/></p><a class="btn primary" href="${pageContext.request.contextPath}/login">Return to home</a></div>
<%@ include file="footer.jspf" %>
