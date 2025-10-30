// toast.js
document.addEventListener("DOMContentLoaded", () => {
    window.toastEl = document.getElementById("toastMsg");
    window.toastBody = document.getElementById("toastBody");

    // Nếu chưa có toast, tự động tạo
    if (!toastEl) {
        const container = document.createElement("div");
        container.className = "position-fixed bottom-0 end-0 p-3";
        container.style.zIndex = "9999";
        container.innerHTML = `
            <div id="toastMsg" class="toast align-items-center text-bg-primary border-0" 
                role="alert" aria-live="assertive" aria-atomic="true">
                <div class="d-flex">
                    <div id="toastBody" class="toast-body">Thông báo...</div>
                    <button type="button" class="btn-close btn-close-white me-2 m-auto" 
                        data-bs-dismiss="toast" aria-label="Close"></button>
                </div>
            </div>`;
        document.body.appendChild(container);
        window.toastEl = document.getElementById("toastMsg");
        window.toastBody = document.getElementById("toastBody");
    }

    window.toast = new bootstrap.Toast(window.toastEl);
});

/**
 * Hiển thị thông báo Toast toàn cục
 * @param {string} message - nội dung hiển thị
 * @param {string} type - kiểu Bootstrap: primary | success | warning | danger | info
 */
window.showToast = function (message, type = "primary") {
    if (!window.toastEl || !window.toastBody) {
        console.warn("⚠️ Toast chưa được khởi tạo!");
        return;
    }
    window.toastEl.className = `toast align-items-center text-bg-${type} border-0`;
    window.toastBody.innerText = message;
    window.toast.show();
};
