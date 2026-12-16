<div class="section-head">
    <h1>Nhân viên</h1>
    <button id="open-create" class="btn btn-primary">+ Thêm nhân viên</button>
</div>

<div id="success" class="alert alert-success" hidden></div>
<div id="error" class="alert alert-error" hidden></div>
<p id="empty" class="empty" hidden>Chưa có nhân viên nào.</p>

<div id="table-wrap" class="table-wrap" hidden>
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
        <tbody id="employee-rows"></tbody>
    </table>
</div>

<nav id="pagination" class="pagination" hidden>
    <button id="prev" class="btn btn-sm">‹ Trước</button>
    <span id="page-info" class="page-info"></span>
    <button id="next" class="btn btn-sm">Sau ›</button>
</nav>

<dialog id="create-dialog" class="dialog">
    <form id="create-form" class="form">
        <h2 id="dialog-title">Thêm nhân viên</h2>
        <div class="field-row">
            <div class="field">
                <label for="create-code">Mã</label>
                <input id="create-code" name="code" maxlength="10" required>
            </div>
            <div class="field">
                <label for="create-name">Họ tên</label>
                <input id="create-name" name="name" maxlength="100" required>
            </div>
        </div>
        <div class="field-row">
            <div class="field">
                <label for="create-phone">Số điện thoại</label>
                <input id="create-phone" name="phone" maxlength="15" required>
            </div>
            <div class="field">
                <label for="create-position">Chức vụ</label>
                <select id="create-position" name="position" required>
                    <option value="">-- Chọn chức vụ --</option>
                    <option>Quản lý</option>
                    <option>Phục vụ</option>
                    <option>Thu ngân</option>
                    <option>Pha chế</option>
                    <option>Bảo vệ</option>
                    <option>Kỹ thuật âm thanh</option>
                </select>
            </div>
        </div>
        <div class="field">
            <label for="create-salary">Lương</label>
            <input id="create-salary" name="salary" type="number" min="0" step="1000" required>
        </div>
        <div id="create-error" class="alert alert-error" hidden></div>
        <div class="form-actions">
            <button type="button" id="cancel-create" class="btn">Hủy</button>
            <button type="submit" class="btn btn-primary">Lưu</button>
        </div>
    </form>
</dialog>

<dialog id="detail-dialog" class="dialog">
    <div class="form">
        <h2>Chi tiết nhân viên</h2>
        <p id="detail-loading" class="muted">Đang tải...</p>
        <div id="detail-body" hidden>
            <dl class="detail-list">
                <dt>Mã</dt>
                <dd id="detail-code" class="mono"></dd>
                <dt>Họ tên</dt>
                <dd id="detail-name"></dd>
                <dt>Số điện thoại</dt>
                <dd id="detail-phone"></dd>
                <dt>Chức vụ</dt>
                <dd id="detail-position"></dd>
                <dt>Lương</dt>
                <dd id="detail-salary"></dd>
            </dl>
        </div>
        <div id="detail-error" class="alert alert-error" hidden></div>
        <div class="form-actions">
            <button type="button" id="close-detail" class="btn">Đóng</button>
        </div>
    </div>
</dialog>

<script src="static/js/employees.js"></script>
