const moneyFormat = new Intl.NumberFormat("vi-VN");
let currentEmployeePage = 1;
let editingCode = null;

function initEmployeePage() {
    document.getElementById("prev").addEventListener("click", () => loadEmployees(currentEmployeePage - 1));
    document.getElementById("next").addEventListener("click", () => loadEmployees(currentEmployeePage + 1));
    document.getElementById("open-create").addEventListener("click", openCreateDialog);
    document.getElementById("cancel-create").addEventListener("click", () => document.getElementById("create-dialog").close());
    document.getElementById("create-form").addEventListener("submit", createEmployee);
    document.getElementById("close-detail").addEventListener("click", () => document.getElementById("detail-dialog").close());
    loadEmployees(1);
}

function openCreateDialog() {
    const form = document.getElementById("create-form");
    form.reset();
    editingCode = null;
    document.getElementById("create-code").readOnly = false;
    document.getElementById("dialog-title").textContent = "Thêm nhân viên";
    document.getElementById("create-error").hidden = true;
    document.getElementById("success").hidden = true;
    document.getElementById("create-dialog").showModal();
    document.getElementById("create-code").focus();
}

function openEditDialog(employee) {
    document.getElementById("create-form").reset();
    editingCode = employee.code;
    document.getElementById("create-code").value = employee.code;
    document.getElementById("create-code").readOnly = true;
    document.getElementById("create-name").value = employee.name;
    document.getElementById("create-phone").value = employee.phone;
    document.getElementById("create-position").value = employee.position;
    document.getElementById("create-salary").value = employee.salary;
    document.getElementById("dialog-title").textContent = "Sửa nhân viên";
    document.getElementById("create-error").hidden = true;
    document.getElementById("success").hidden = true;
    document.getElementById("create-dialog").showModal();
    document.getElementById("create-name").focus();
}

async function createEmployee(event) {
    event.preventDefault();
    const form = event.target;
    const errorBox = document.getElementById("create-error");
    const submitButton = form.querySelector("button[type=submit]");
    const body = Object.fromEntries(new FormData(form));
    body.salary = Number(body.salary);
    const isEdit = editingCode !== null;

    errorBox.hidden = true;
    submitButton.disabled = true;
    try {
        const response = await fetch("api/employees", {
            method: isEdit ? "PUT" : "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body)
        });
        if (!response.ok) {
            throw new Error(await readErrorMessage(response));
        }
        document.getElementById("create-dialog").close();
        const successBox = document.getElementById("success");
        successBox.textContent = (isEdit ? "Đã sửa nhân viên " : "Đã thêm nhân viên ") + body.code.trim() + " - " + body.name.trim();
        successBox.hidden = false;
        loadEmployees(isEdit ? currentEmployeePage : 1);
    } catch (error) {
        errorBox.textContent = error.message;
        errorBox.hidden = false;
    } finally {
        submitButton.disabled = false;
    }
}

async function deleteEmployee(employee) {
    if (!confirm("Xóa nhân viên " + employee.code + " - " + employee.name + "?")) {
        return;
    }
    const successBox = document.getElementById("success");
    const errorBox = document.getElementById("error");
    successBox.hidden = true;
    errorBox.hidden = true;
    try {
        const response = await fetch("api/employees?code=" + encodeURIComponent(employee.code), {
            method: "DELETE"
        });
        if (!response.ok) {
            throw new Error(await readErrorMessage(response));
        }
        successBox.textContent = "Đã xóa nhân viên " + employee.code + " - " + employee.name;
        successBox.hidden = false;
        loadEmployees(currentEmployeePage);
    } catch (error) {
        errorBox.textContent = error.message;
        errorBox.hidden = false;
    }
}

async function viewEmployee(code) {
    const loading = document.getElementById("detail-loading");
    const body = document.getElementById("detail-body");
    const errorBox = document.getElementById("detail-error");
    loading.hidden = false;
    body.hidden = true;
    errorBox.hidden = true;
    document.getElementById("detail-dialog").showModal();
    try {
        const response = await fetch("api/employees?code=" + encodeURIComponent(code));
        if (!response.ok) {
            throw new Error(await readErrorMessage(response));
        }
        const employee = await response.json();
        document.getElementById("detail-code").textContent = employee.code;
        document.getElementById("detail-name").textContent = employee.name;
        document.getElementById("detail-phone").textContent = employee.phone;
        document.getElementById("detail-position").textContent = employee.position;
        document.getElementById("detail-salary").textContent = moneyFormat.format(employee.salary) + " đ";
        body.hidden = false;
    } catch (error) {
        errorBox.textContent = error.message;
        errorBox.hidden = false;
    } finally {
        loading.hidden = true;
    }
}

async function readErrorMessage(response) {
    try {
        const data = await response.json();
        return typeof data === "string" ? data : data.message;
    } catch (error) {
        return "Lỗi " + response.status;
    }
}

async function loadEmployees(page) {
    const errorBox = document.getElementById("error");
    errorBox.hidden = true;
    try {
        const response = await fetch("api/employees?page=" + page);
        if (!response.ok) {
            throw new Error("Lỗi " + response.status);
        }
        const data = await response.json();
        currentEmployeePage = data.page;
        renderEmployeeTable(data);
        renderEmployeePagination(data);
    } catch (error) {
        errorBox.textContent = "Không tải được danh sách nhân viên (" + error.message + ")";
        errorBox.hidden = false;
    }
}

function renderEmployeeTable(data) {
    const rows = document.getElementById("employee-rows");
    rows.innerHTML = "";
    data.content.forEach((employee, index) => {
        const tr = document.createElement("tr");
        addCell(tr, data.totalElements - data.offset - index);
        addCell(tr, employee.code, "mono");
        addCell(tr, employee.name);
        addCell(tr, employee.phone);
        addCell(tr, employee.position);
        addCell(tr, moneyFormat.format(employee.salary) + " đ", "num");
        const actionCell = document.createElement("td");
        actionCell.className = "actions";
        const viewButton = document.createElement("button");
        viewButton.textContent = "Xem";
        viewButton.className = "btn btn-sm";
        viewButton.addEventListener("click", () => viewEmployee(employee.code));
        actionCell.appendChild(viewButton);
        const editButton = document.createElement("button");
        editButton.textContent = "Sửa";
        editButton.className = "btn btn-sm";
        editButton.addEventListener("click", () => openEditDialog(employee));
        actionCell.appendChild(editButton);
        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Xóa";
        deleteButton.className = "btn btn-sm btn-danger";
        deleteButton.addEventListener("click", () => deleteEmployee(employee));
        actionCell.appendChild(deleteButton);
        tr.appendChild(actionCell);
        rows.appendChild(tr);
    });
    document.getElementById("table-wrap").hidden = data.content.length === 0;
    document.getElementById("empty").hidden = data.content.length > 0;
}

function addCell(tr, value, className) {
    const td = document.createElement("td");
    td.textContent = value;
    if (className) {
        td.className = className;
    }
    tr.appendChild(td);
}

function renderEmployeePagination(data) {
    document.getElementById("pagination").hidden = data.totalPages <= 1;
    document.getElementById("page-info").textContent =
        "Trang " + data.page + " / " + data.totalPages + " · " + data.totalElements + " nhân viên";
    document.getElementById("prev").disabled = data.first;
    document.getElementById("next").disabled = data.last;
}

initEmployeePage();
