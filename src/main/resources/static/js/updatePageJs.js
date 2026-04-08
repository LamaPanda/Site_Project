// Обновление счетчиков символов
document.getElementById('author').addEventListener('input', function() {
    document.getElementById('author-count').textContent = this.value.length;
});

document.getElementById('group').addEventListener('input', function() {
    document.getElementById('group-count').textContent = this.value.length;
});

document.getElementById('university').addEventListener('input', function() {
    document.getElementById('university-count').textContent = this.value.length;
});

document.getElementById('description').addEventListener('input', function() {
    document.getElementById('description-count').textContent = this.value.length;
});
