<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${editing ? 'Sửa món' : 'Thêm món'}"/>
<c:set var="active" value="menu"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="card form" method="post" action="${ctx}/menu" novalidate>
    <%@ include file="/WEB-INF/views/common/errors.jspf" %>

    <input type="hidden" name="action" value="${editing ? 'update' : 'create'}">

    <div class="field">
        <label for="code">Mã món</label>
        <input id="code" name="code" value="<c:out value="${item.code}"/>" placeholder="VD: MN001" ${editing ? 'readonly' : ''}>
    </div>

    <div class="field">
        <label for="name">Tên món</label>
        <input id="name" name="name" value="<c:out value="${item.name}"/>" placeholder="VD: Bia SaiGon">
    </div>

    <div class="field">
        <label for="price">Giá (VND)</label>
        <input id="price" name="price" type="number" value="${item.price}" placeholder="VD: 15000">
    </div>

    <div class="form-actions">
        <a class="btn" href="${ctx}/menu">Hủy</a>
        <button class="btn btn-primary" type="submit">${editing ? 'Lưu thay đổi' : 'Thêm món'}</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
