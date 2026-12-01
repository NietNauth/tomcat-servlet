<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Không tìm thấy trang"/>
<%@ include file="/WEB-INF/views/common/header.jspf" %>

<div class="error-page">
    <div class="error-code">404</div>
    <h1>Không tìm thấy trang</h1>
    <p class="muted">Đường dẫn bạn mở không tồn tại hoặc đã bị xóa.</p>
    <a class="btn btn-primary" href="${ctx}/">Về trang tổng quan</a>
</div>

<%@ include file="/WEB-INF/views/common/footer.jspf" %>
