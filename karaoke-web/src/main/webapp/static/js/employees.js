const moneyFormat = new Intl.NumberFormat("vi-VN");
let currentEmployeePage = 1;

function initEmployeePage() {
    document.getElementById("prev").addEventListener("click", () => loadEmployees(currentEmployeePage - 1));
    document.getElementById("next").addEventListener("click", () => loadEmployees(currentEmployeePage + 1));
    loadEmployees(1);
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
        addCell(tr, data.offset + index + 1);
        addCell(tr, employee.code, "mono");
        addCell(tr, employee.name);
        addCell(tr, employee.phone);
        addCell(tr, employee.position);
        addCell(tr, moneyFormat.format(employee.salary) + " đ", "num");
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
