// Закрытие модального окна при клике вне его
window.onclick = function(event) {
    const modal = document.getElementById('deleteModal');
    if (event.target === modal) {
        modal.style.display = 'none';
    }
}

// Предотвращение закрытия при клике на содержимое
document.querySelector('.modal-content').addEventListener('click', function(event) {
    event.stopPropagation();
});
