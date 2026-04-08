// Валидация формы
function validateForm() {
    let isValid = true;

    // Валидация ФИО
    const fio = document.getElementById('fio');
    if (!fio.value.trim()) {
        showError('fioError');
        fio.classList.add('error');
        isValid = false;
    } else {
        hideError('fioError');
        fio.classList.remove('error');
    }

    // Валидация даты
    const date = document.getElementById('dateOfBirth');
    if (!date.value) {
        showError('dateError');
        date.classList.add('error');
        isValid = false;
    } else {
        hideError('dateError');
        date.classList.remove('error');
    }

    // Валидация работы
    const work = document.getElementById('work');
    if (!work.value.trim()) {
        showError('workError');
        work.classList.add('error');
        isValid = false;
    } else {
        hideError('workError');
        work.classList.remove('error');
    }

    if (isValid) {
        // Показываем прогресс сохранения
        document.getElementById('saveProgress').classList.add('show');
        document.getElementById('saveBtn').disabled = true;

        // Имитация сохранения (в реальности уберется)
        setTimeout(function() {
            document.getElementById('saveProgress').classList.remove('show');
            document.getElementById('saveBtn').disabled = false;
            showSuccessNotification();
        }, 2000);
    }

    return isValid;
}

// Валидация ФИО в реальном времени
function validateFio(input) {
    if (input.value.trim()) {
        hideError('fioError');
        input.classList.remove('error');
    }
}

// Валидация даты
function validateDate(input) {
    if (input.value) {
        hideError('dateError');
        input.classList.remove('error');

        // Автоматический расчет возраста
        const birthDate = new Date(input.value);
        const today = new Date();
        let age = today.getFullYear() - birthDate.getFullYear();
        const monthDiff = today.getMonth() - birthDate.getMonth();

        if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birthDate.getDate())) {
            age--;
        }

        // Обновляем поле возраста
        document.getElementById('age').value = age;
    }
}

// Показать ошибку
function showError(errorId) {
    document.getElementById(errorId).classList.add('show');
}

// Скрыть ошибку
function hideError(errorId) {
    document.getElementById(errorId).classList.remove('show');
}

// Показать уведомление об успехе
function showSuccessNotification() {
    const notification = document.getElementById('successNotification');
    notification.classList.add('show');

    setTimeout(function() {
        notification.classList.remove('show');
    }, 3000);
}

// Автоматический расчет возраста при загрузке страницы
window.onload = function() {
    const dateInput = document.getElementById('dateOfBirth');
    if (dateInput.value) {
        validateDate(dateInput);
    }
}

// Предупреждение при попытке уйти с несохраненными изменениями
let formChanged = false;

document.querySelectorAll('input, textarea').forEach(input => {
    input.addEventListener('change', function() {
        formChanged = true;
    });
});

window.addEventListener('beforeunload', function(e) {
    if (formChanged) {
        e.preventDefault();
        e.returnValue = '';
    }
});
