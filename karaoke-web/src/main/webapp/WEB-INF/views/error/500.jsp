<%@ page isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Lỗi máy chủ"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="error-page">
    <div class="error-code">500</div>
    <h1>Có lỗi xảy ra</h1>
    <p class="muted">Máy chủ gặp sự cố khi xử lý yêu cầu. Xem log trên console để biết chi tiết.</p>
    <a class="btn btn-primary" href="${ctx}/">Về trang tổng quan</a>
</div>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
