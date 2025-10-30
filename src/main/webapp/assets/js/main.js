document.addEventListener("DOMContentLoaded", () => {
    console.log("PhongTroMVC loaded!");
});

document.addEventListener("DOMContentLoaded", () => {
    const btnDelete = document.getElementById("btnDelete");
    const deleteModal = new bootstrap.Modal(document.getElementById("confirmDeleteModal"));
    const selectedContainer = document.getElementById("selectedIdsContainer");

    btnDelete.addEventListener("click", () => {
        selectedContainer.innerHTML = "";
        const selected = document.querySelectorAll("input[name='selectedIds']:checked");
        if (selected.length === 0) {
            showToast("⚠️ Vui lòng chọn ít nhất một phòng trọ để xóa!", "warning");
            return;
        }
        selected.forEach(cb => {
            const hidden = document.createElement("input");
            hidden.type = "hidden";
            hidden.name = "selectedIds";
            hidden.value = cb.value;
            selectedContainer.appendChild(hidden);
        });
        deleteModal.show();
    });
});

