<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${editing ? 'Sửa nhân viên' : 'Thêm nhân viên'}"/>
<c:set var="active" value="employees"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="card form" method="post" action="${ctx}/employees" novalidate>
    <%@ include file="/WEB-INF/views/common/errors.jspf" %>

    <input type="hidden" name="action" value="${editing ? 'update' : 'create'}">

    <div class="field">
        <label for="code">Mã nhân viên</label>
        <input id="code" name="code" value="<c:out value="${employee.code}"/>" placeholder="VD: NV001" ${editing ? 'readonly' : ''}>
    </div>

    <div class="field">
        <label for="name">Họ tên</label>
        <input id="name" name="name" value="<c:out value="${employee.name}"/>" placeholder="VD: Nguyễn Văn An">
    </div>

    <div class="field">
        <label for="phone">Số điện thoại</label>
        <input id="phone" name="phone" type="tel" value="<c:out value="${employee.phone}"/>" placeholder="VD: 0901234567">
    </div>

    <div class="field">
        <label for="position">Chức vụ</label>
        <select id="position" name="position">
            <option value="">-- Chọn chức vụ --</option>
            <c:forEach items="${positions}" var="p">
                <option value="${p}" ${employee.position == p ? 'selected' : ''}>${p}</option>
            </c:forEach>
        </select>
    </div>

    <div class="field">
        <label for="salary">Lương (VND)</label>
        <input id="salary" name="salary" type="number" value="<c:out value="${employee.salary}"/>" placeholder="VD: 8000000">
    </div>

    <div class="form-actions">
        <a class="btn" href="${ctx}/employees">Hủy</a>
        <button class="btn btn-primary" type="submit">${editing ? 'Lưu thay đổi' : 'Thêm nhân viên'}</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
