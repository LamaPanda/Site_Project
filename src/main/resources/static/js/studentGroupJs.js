// Функции для модального окна удаления одного студента
function showDeleteModal(button) {
    document.getElementById('deleteModal').style.display = 'flex';
    document.getElementById('studentId').value = button.dataset.id;
    document.getElementById('studentName').textContent = button.dataset.name;
}

function hideDeleteModal() {
    document.getElementById('deleteModal').style.display = 'none';
}

window.onclick = function(event) {
    const modal = document.getElementById('deleteModal');
    if (event.target === modal) {
        modal.style.display = 'none';
    }
}

// Функции для модального окна удаления всех студентов
function showDeleteAllModal() {
    document.getElementById('deleteAllModal').style.display = 'flex';
}

function hideDeleteAllModal() {
    document.getElementById('deleteAllModal').style.display = 'none';
}

// Закрытие модального окна при клике вне его
window.onclick = function(event) {
    const deleteModal = document.getElementById('deleteModal');
    const deleteAllModal = document.getElementById('deleteAllModal');

    if (event.target === deleteModal) {
        deleteModal.style.display = 'none';
    }
    if (event.target === deleteAllModal) {
        deleteAllModal.style.display = 'none';
    }
}

// Предотвращение закрытия модального окна при клике на его содержимое
document.querySelectorAll('.modal-content').forEach(content => {
    content.addEventListener('click', function(event) {
        event.stopPropagation();
    });
});
