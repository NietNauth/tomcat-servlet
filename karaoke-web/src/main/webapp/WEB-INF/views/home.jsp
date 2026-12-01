<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Tổng quan"/>
<c:set var="active" value="home"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<h1>Tổng quan</h1>

<section class="stats">
    <a class="stat" href="${ctx}/rooms">
        <span class="stat-label">Phòng hát</span>
        <span class="stat-value">${rooms.size()}</span>
    </a>
    <a class="stat stat-green" href="${ctx}/rooms?filter=available">
        <span class="stat-label">Phòng trống</span>
        <span class="stat-value">${availableCount}</span>
    </a>
    <a class="stat" href="${ctx}/bookings">
        <span class="stat-label">Đơn đặt phòng</span>
        <span class="stat-value">${bookingCount}</span>
    </a></section>

<div class="section-head">
    <h2>Trạng thái phòng</h2>
    <a class="btn btn-primary" href="${ctx}/bookings?action=new">+ Đặt phòng</a>
</div>

<c:choose>
    <c:when test="${empty rooms}">
        <p class="empty">Chưa có phòng nào.</p>
    </c:when>
    <c:otherwise>
        <div class="room-grid">
            <c:forEach items="${rooms}" var="room">
                <div class="room-card ${room.occupied ? 'busy' : 'free'}">
                    <div class="room-code">${room.code}</div>
                    <div class="room-name"><c:out value="${room.name}"/></div>
                    <div class="room-price"><fmt:formatNumber value="${room.price}" pattern="#,##0"/> đ/giờ</div>
                    <span class="badge ${room.occupied ? 'badge-red' : 'badge-green'}">
                        ${room.occupied ? 'Có khách' : 'Trống'}
                    </span>
                </div>
            </c:forEach>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
