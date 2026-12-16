<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Đăng nhập - Karaoke Manager</title>
    <link rel="stylesheet" href="static/css/style.css">
</head>
<body>
<main class="login-wrap">
    <form id="login-form" class="card form login-card">
        <h1>Karaoke Manager</h1>
        <p class="muted">Đăng nhập để tiếp tục</p>
        <div class="field">
            <label for="username">Tên đăng nhập</label>
            <input id="username" name="username" maxlength="50" autocomplete="username" required autofocus>
        </div>
        <div class="field">
            <label for="password">Mật khẩu</label>
            <input id="password" name="password" type="password" autocomplete="current-password" required>
        </div>
        <div id="login-error" class="alert alert-error" hidden></div>
        <button type="submit" class="btn btn-primary login-submit">Đăng nhập</button>
    </form>
</main>
<script src="static/js/login.js"></script>
</body>
</html>
