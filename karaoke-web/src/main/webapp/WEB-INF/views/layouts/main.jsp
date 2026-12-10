<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Karaoke Manager</title>
    <link rel="stylesheet" href="static/css/style.css">
</head>
<body>
<%@ include file="/WEB-INF/views/components/header.jsp" %>

<div class="layout">
    <%@ include file="/WEB-INF/views/components/sidebar.jsp" %>

    <main class="content">
        <jsp:include page="${content}"/>
    </main>
</div>

<%@ include file="/WEB-INF/views/components/footer.jsp" %>

<script src="static/js/layout.js"></script>
</body>
</html>
