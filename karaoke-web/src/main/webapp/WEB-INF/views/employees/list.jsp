<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Nhân viên"/>
<c:set var="active" value="employees"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="section-head">
    <h1>Nhân viên</h1>
    <a class="btn btn-primary" href="${ctx}/employees?action=new">+ Thêm nhân viên</a>
</div>

<c:choose>
    <c:when test="${empty employeePage.content}">
        <p class="empty">Chưa có nhân viên nào.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>STT</th>
                    <th>Mã</th>
                    <th>Họ tên</th>
                    <th>Số điện thoại</th>
                    <th>Chức vụ</th>
                    <th class="num">Lương</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${employeePage.content}" var="employee" varStatus="s">
                    <tr>
                        <td>${employeePage.offset + s.count}</td>
                        <td class="mono">${employee.code}</td>
                        <td><c:out value="${employee.name}"/></td>
                        <td class="mono"><c:out value="${employee.phone}"/></td>
                        <td><c:out value="${employee.position}"/></td>
                        <td class="num"><fmt:formatNumber value="${employee.salary}" pattern="#,##0"/> đ</td>
                        <td class="actions">
                            <a class="btn btn-sm" href="${ctx}/employees?action=edit&code=${employee.code}">Sửa</a>
                            <form method="post" action="${ctx}/employees"
                                  onsubmit="return confirm('Xóa nhân viên ${employee.code}?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="code" value="${employee.code}">
                                <button class="btn btn-sm btn-danger">Xóa</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <c:set var="pager" value="${employeePage}"/>
        <c:set var="pageUrl" value="${ctx}/employees?"/>
        <%@ include file="/WEB-INF/views/common/pagination.jspf" %>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
