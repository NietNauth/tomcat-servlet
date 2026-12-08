<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Thực đơn"/>
<c:set var="active" value="menu"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="section-head">
    <h1>Thực đơn</h1>
    <a class="btn btn-primary" href="${ctx}/menu?action=new">+ Thêm món</a>
</div>

<c:choose>
    <c:when test="${empty menuPage.content}">
        <p class="empty">Chưa có món nào.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>STT</th>
                    <th>Mã</th>
                    <th>Tên món</th>
                    <th class="num">Giá</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${menuPage.content}" var="item" varStatus="s">
                    <tr>
                        <td>${menuPage.offset + s.count}</td>
                        <td class="mono">${item.code}</td>
                        <td><c:out value="${item.name}"/></td>
                        <td class="num"><fmt:formatNumber value="${item.price}" pattern="#,##0"/> đ</td>
                        <td class="actions">
                            <a class="btn btn-sm" href="${ctx}/menu?action=edit&code=${item.code}">Sửa</a>
                            <form method="post" action="${ctx}/menu"
                                  onsubmit="return confirm('Xóa món ${item.code}?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="code" value="${item.code}">
                                <button class="btn btn-sm btn-danger">Xóa</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <c:set var="pager" value="${menuPage}"/>
        <c:set var="pageUrl" value="${ctx}/menu?"/>
        <%@ include file="/WEB-INF/views/common/pagination.jspf" %>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
