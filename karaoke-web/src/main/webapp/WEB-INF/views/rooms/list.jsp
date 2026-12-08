<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Phòng hát"/>
<c:set var="active" value="rooms"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="section-head">
    <h1>Phòng hát</h1>
    <a class="btn btn-primary" href="${ctx}/rooms?action=new">+ Thêm phòng</a>
</div>

<div class="tabs">
    <a href="${ctx}/rooms" class="${filter == 'all' ? 'active' : ''}">Tất cả</a>
    <a href="${ctx}/rooms?filter=available" class="${filter == 'available' ? 'active' : ''}">Phòng trống</a>
</div>

<c:choose>
    <c:when test="${empty roomPage.content}">
        <p class="empty">${filter == 'available' ? 'Không có phòng nào trống.' : 'Chưa có phòng nào.'}</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>STT</th>
                    <th>Mã</th>
                    <th>Tên phòng</th>
                    <th class="num">Giá / giờ</th>
                    <th>Trạng thái</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${roomPage.content}" var="room" varStatus="s">
                    <tr>
                        <td>${roomPage.offset + s.count}</td>
                        <td class="mono">${room.code}</td>
                        <td><c:out value="${room.name}"/></td>
                        <td class="num"><fmt:formatNumber value="${room.price}" pattern="#,##0"/> đ</td>
                        <td>
                            <span class="badge ${room.occupied ? 'badge-red' : 'badge-green'}">
                                ${room.occupied ? 'Có khách' : 'Trống'}
                            </span>
                        </td>
                        <td class="actions">
                            <a class="btn btn-sm" href="${ctx}/rooms?action=edit&code=${room.code}">Sửa</a>
                            <form method="post" action="${ctx}/rooms"
                                  onsubmit="return confirm('Xóa phòng ${room.code}?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="code" value="${room.code}">
                                <button class="btn btn-sm btn-danger" ${room.occupied ? 'disabled title="Phòng đang có khách"' : ''}>Xóa</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <c:set var="pager" value="${roomPage}"/>
        <c:set var="pageUrl" value="${ctx}/rooms?filter=${filter}&"/>
        <%@ include file="/WEB-INF/views/common/pagination.jspf" %>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
