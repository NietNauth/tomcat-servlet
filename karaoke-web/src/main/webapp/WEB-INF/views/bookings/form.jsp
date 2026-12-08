<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${editing ? 'Sửa đơn đặt phòng' : 'Đặt phòng mới'}"/>
<c:set var="active" value="bookings"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="card form" method="post" action="${ctx}/bookings" novalidate>
    <%@ include file="/WEB-INF/views/common/errors.jspf" %>

    <input type="hidden" name="action" value="${editing ? 'update' : 'create'}">

    <div class="field">
        <label for="code">Mã hóa đơn</label>
        <c:choose>
            <c:when test="${editing}">
                <input id="code" name="code" value="<c:out value="${booking.code}"/>" readonly>
            </c:when>
            <c:otherwise>
                <input id="code" value="Tự động tạo khi lưu" disabled>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="field">
        <label for="roomCode">Phòng</label>
        <select id="roomCode" name="roomCode">
            <option value="">-- Chọn phòng --</option>
            <c:forEach items="${rooms}" var="room">
                <option value="${room.code}" ${booking.roomCode == room.code ? 'selected' : ''}>
                    ${room.code} - <c:out value="${room.name}"/>
                    (<fmt:formatNumber value="${room.price}" pattern="#,##0"/> đ/giờ)
                </option>
            </c:forEach>
        </select>
    </div>

    <div class="field">
        <label for="customerName">Tên khách hàng</label>
        <input id="customerName" name="customerName" value="<c:out value="${booking.customerName}"/>" placeholder="VD: Nguyễn Văn An" maxlength="100">
    </div>

    <div class="field-row">
        <div class="field">
            <label for="date">Ngày đặt</label>
            <input id="date" name="date" type="date" value="${booking.date}">
        </div>
        <div class="field">
            <label for="time">Giờ đặt</label>
            <input id="time" name="time" type="time" value="${booking.time}">
        </div>
    </div>

    <div class="form-actions">
        <a class="btn" href="${ctx}/bookings">Hủy</a>
        <button class="btn btn-primary" type="submit">${editing ? 'Lưu thay đổi' : 'Đặt phòng'}</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
