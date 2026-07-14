document.addEventListener('DOMContentLoaded', function () {
    const checkAll = document.getElementById('checkAll');
    const checkboxes = document.querySelectorAll('.product-checkbox');
    if (checkAll && checkboxes.length > 0) {
        checkAll.addEventListener('change', function () {
            checkboxes.forEach(cb => cb.checked = this.checked);
        });
        checkboxes.forEach(cb => {
            cb.addEventListener('change', function () {
                if (!this.checked) {
                    checkAll.checked = false;
                } else {
                    const allChecked = Array.from(checkboxes).every(c => c.checked);
                    checkAll.checked = allChecked;
                }
            });
        });
    }
    const btnDeleteSelected = document.getElementById('btnDeleteSelected');
    const btnConfirmDelete = document.getElementById('btnConfirmDelete');
    const deleteForm = document.getElementById('deleteForm');
    const selectedProductList = document.getElementById('selectedProductList');

    const deleteModalEl = document.getElementById('deleteConfirmModal');
    let deleteModalInstance = null;
    if (deleteModalEl) {
        deleteModalInstance = new bootstrap.Modal(deleteModalEl);
    }
    if (btnDeleteSelected && deleteForm && deleteModalInstance && selectedProductList) {
        btnDeleteSelected.addEventListener('click', function () {
            const checkedBoxes = Array.from(checkboxes).filter(cb => cb.checked);

            if (checkedBoxes.length === 0) {
                alert('Vui lòng chọn ít nhất một sản phẩm để xóa!');
                return;
            }

            selectedProductList.innerHTML = '';

            checkedBoxes.forEach(cb => {
                const productName = cb.getAttribute('data-name');
                const li = document.createElement('li');
                li.className = 'list-group-item d-flex align-items-center py-2 border-0 bg-transparent text-secondary';
                li.innerHTML = `<i class="bi bi-trash text-danger me-2"></i> <span>${productName}</span>`;
                selectedProductList.appendChild(li);
            });

            deleteModalInstance.show();
        });
    }
    if (btnConfirmDelete && deleteForm) {
        btnConfirmDelete.addEventListener('click', function () {
            deleteForm.submit();
        });
    }
});