<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Đặt phòng"/>
<c:set var="active" value="bookings"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="section-head">
    <h1>Đặt phòng</h1>
    <a class="btn btn-primary" href="${ctx}/bookings?action=new">+ Đặt phòng</a>
</div>

<c:choose>
    <c:when test="${empty bookingPage.content}">
        <p class="empty">Chưa có đơn đặt phòng nào.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>STT</th>
                    <th>Mã đơn</th>
                    <th>Phòng</th>
                    <th>Khách hàng</th>
                    <th>Ngày</th>
                    <th>Giờ</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${bookingPage.content}" var="b" varStatus="s">
                    <tr>
                        <td>${bookingPage.offset + s.count}</td>
                        <td class="mono">${b.code}</td>
                        <td class="mono">${b.roomCode}</td>
                        <td><c:out value="${b.customerName}"/></td>
                        <td>${b.dateText}</td>
                        <td>${b.timeText}</td>
                        <td class="actions">
                            <a class="btn btn-sm" href="${ctx}/bookings?action=edit&code=${b.code}">Sửa</a>
                            <form method="post" action="${ctx}/bookings"
                                  onsubmit="return confirm('Xóa đơn ${b.code} và trả phòng ${b.roomCode}?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="code" value="${b.code}">
                                <button class="btn btn-sm btn-danger">Xóa</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <c:set var="pager" value="${bookingPage}"/>
        <c:set var="pageUrl" value="${ctx}/bookings?"/>
        <%@ include file="/WEB-INF/views/common/pagination.jspf" %>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
