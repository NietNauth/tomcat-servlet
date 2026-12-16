document.getElementById("login-form").addEventListener("submit", login);

async function login(event) {
    event.preventDefault();
    const form = event.target;
    const errorBox = document.getElementById("login-error");
    const submitButton = form.querySelector("button[type=submit]");

    errorBox.hidden = true;
    submitButton.disabled = true;
    try {
        const response = await fetch("api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(Object.fromEntries(new FormData(form)))
        });
        if (!response.ok) {
            throw new Error(await readLoginError(response));
        }
        location.href = "employees";
    } catch (error) {
        errorBox.textContent = error.message;
        errorBox.hidden = false;
        submitButton.disabled = false;
    }
}

async function readLoginError(response) {
    try {
        const data = await response.json();
        return typeof data === "string" ? data : data.message;
    } catch (error) {
        return "Lỗi " + response.status;
    }
}
