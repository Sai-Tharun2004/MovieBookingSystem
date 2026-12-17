<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Select seats"/>
<%@ include file="header.jspf" %>

<a class="back" href="${pageContext.request.contextPath}/user/shows?movie=${show.movie_id}&amp;theater=${show.theater_id}">← Change showtime</a>
<div class="page-heading"><p class="eyebrow">CHOOSE YOUR SEATS</p><h1><c:out value="${show.title}"/></h1><p class="muted"><c:out value="${show.theater}"/> · <c:out value="${show.screen}"/> · <c:out value="${show.start_time}"/></p></div>
<form method="post" action="${pageContext.request.contextPath}/user/book" id="seatForm" data-price="${show.price}">
<input type="hidden" name="csrf" value="${sessionScope.csrf}"><input type="hidden" name="show" value="${show.id}">
<div class="seat-workspace"><div class="card seat-card"><div class="screen-line"></div><p class="screen-caption">SCREEN</p>
<div class="seat-scroll"><div class="seat-map"><c:forEach items="${layout}" var="row" varStatus="loop"><div class="seat-row"><span class="row-number">${row[0].label.substring(0,1)}</span><c:forEach items="${row}" var="seat">
<c:choose><c:when test="${seat.booked}"><label class="seat unavailable" title="Booked"><input type="checkbox" disabled aria-label="Seat ${seat.label} booked"><span>${seat.label}</span></label></c:when><c:otherwise><label class="seat"><input type="checkbox" name="seats" value="${seat.label}" aria-label="Seat ${seat.label}"><span>${seat.label}</span></label></c:otherwise></c:choose>
</c:forEach></div></c:forEach></div></div>
<div class="legend"><span><i class="legend-key"></i> Available</span><span><i class="legend-key selected"></i> Selected</span><span><i class="legend-key unavailable"></i> Booked</span></div></div>
<aside class="card order-summary"><h2>Booking summary</h2><div class="summary-line"><span>Price per seat</span><strong>₹<fmt:formatNumber value="${show.price}" minFractionDigits="2" maxFractionDigits="2"/></strong></div>
<div class="summary-line"><span>Seats selected</span><strong id="seatCount">0</strong></div><p id="selectedSeats" class="muted">Select up to 10 seats.</p>
<div class="summary-line total"><span>Total</span><strong id="totalPrice">₹0.00</strong></div>
<label class="checkbox-row"><input type="checkbox" name="payment" value="yes" required> Confirm simulated payment (no real money charged)</label>
<button class="btn primary full" id="confirmBooking">Confirm booking</button><p class="muted small-text">Seats are reserved only after the booking is confirmed.</p></aside></div></form>
<%@ include file="footer.jspf" %>
