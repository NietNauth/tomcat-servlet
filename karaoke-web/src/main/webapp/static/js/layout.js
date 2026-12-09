const currentPage = location.pathname.split("/").pop() || "employees";

document.querySelectorAll(".menu a").forEach(link => {
    link.classList.toggle("active", link.getAttribute("href") === currentPage);
});

const heading = document.querySelector(".content h1");
if (heading) {
    document.title = heading.textContent + " · Karaoke Manager";
}
