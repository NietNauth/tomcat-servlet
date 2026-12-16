<header class="header">
    <a class="brand" href="./">Karaoke Manager</a>
    <div class="user-box">
        <span class="user-name">${sessionScope.account.fullName}</span>
        <form method="post" action="logout">
            <button type="submit" class="btn btn-sm btn-logout">Đăng xuất</button>
        </form>
    </div>
</header>
