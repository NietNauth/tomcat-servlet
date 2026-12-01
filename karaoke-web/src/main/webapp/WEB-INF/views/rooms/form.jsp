<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${editing ? 'Sửa phòng' : 'Thêm phòng'}"/>
<c:set var="active" value="rooms"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="card form" method="post" action="${ctx}/rooms" novalidate>
    <%@ include file="/WEB-INF/views/common/errors.jspf" %>

    <input type="hidden" name="action" value="${editing ? 'update' : 'create'}">

    <div class="field">
        <label for="code">Mã phòng</label>
        <input id="code" name="code" value="<c:out value="${room.code}"/>" placeholder="VD: P101" ${editing ? 'readonly' : ''}>
    </div>

    <div class="field">
        <label for="name">Tên phòng</label>
        <input id="name" name="name" value="<c:out value="${room.name}"/>" placeholder="VD: Phòng VIP 1">
    </div>

    <div class="field">
        <label for="price">Giá mỗi giờ (VND)</label>
        <input id="price" name="price" type="number" value="${room.price}" placeholder="VD: 150000">
    </div>

    <div class="form-actions">
        <a class="btn" href="${ctx}/rooms">Hủy</a>
        <button class="btn btn-primary" type="submit">${editing ? 'Lưu thay đổi' : 'Thêm phòng'}</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
