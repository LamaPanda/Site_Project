// Валидация полей
function validateField(input, errorId, successId) {
    const errorElement = document.getElementById(errorId);
    const successElement = document.getElementById(successId);

    if (input.id === 'fio') {
        if (input.value.trim().length < 3) {
            showError(errorElement);
            hideSuccess(successElement);
            input.classList.add('error');
            input.classList.remove('valid');
            return false;
        } else {
            hideError(errorElement);
            showSuccess(successElement);
            input.classList.remove('error');
            input.classList.add('valid');
            return true;
        }
    } else if (input.id === 'work') {
        if (!input.value.trim()) {
            showError(errorElement);
            hideSuccess(successElement);
            input.classList.add('error');
            input.classList.remove('valid');
            return false;
        } else {
            hideError(errorElement);
            showSuccess(successElement);
            input.classList.remove('error');
            input.classList.add('valid');
            return true;
        }
    }
}

// Валидация даты
function validateDate(input) {
    const errorElement = document.getElementById('dateError');
    const successElement = document.getElementById('dateSuccess');

    if (!input.value) {
        showError(errorElement);
        hideSuccess(successElement);
        input.classList.add('error');
        input.classList.remove('valid');
        return false;
    } else {
        hideError(errorElement);
        showSuccess(successElement);
        input.classList.remove('error');
        input.classList.add('valid');

        // Расчет возраста
        const birthDate = new Date(input.value);
        const today = new Date();
        let age = today.getFullYear() - birthDate.getFullYear();
        const monthDiff = today.getMonth() - birthDate.getMonth();

        if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birthDate.getDate())) {
            age--;
        }

        // Обновляем поле возраста
        document.getElementById('age').value = age;
        return true;
    }
}


// Валидация всей формы
function validateAndSubmitForm() {
    const fioValid = validateField(document.getElementById('fio'), 'fioError', 'fioSuccess');
    const dateValid = validateDate(document.getElementById('dateOfBirth'));
    const workValid = validateField(document.getElementById('work'), 'workError', 'workSuccess');

    const isValid = fioValid && dateValid && workValid;

    if (isValid) {
        // Показываем прогресс
        document.getElementById('addProgress').classList.add('show');
        document.getElementById('addBtn').disabled = true;

        // Имитация отправки (в реальности уберется)
        setTimeout(function() {
            document.getElementById('addProgress').classList.remove('show');
            document.getElementById('addBtn').disabled = false;
            showSuccessNotification();

            // Перенаправление после успеха
            setTimeout(function() {
                window.location.href = '/students';
            }, 1500);
        }, 2000);
    }

    return isValid;
}

// Обновление прогресса заполнения
function updateProgress() {
    let filled = 0;
    const total = 3; // fio, dateOfBirth, work

    const fio = document.getElementById('fio');
    const date = document.getElementById('dateOfBirth');
    const work = document.getElementById('work');

    if (fio.value.trim().length >= 3) filled++;
    if (date.value) filled++;
    if (work.value.trim()) filled++;

    const percentage = (filled / total) * 100;
    document.getElementById('formProgress').style.width = percentage + '%';
    document.getElementById('filledCount').textContent = filled + '/' + total;
}

// Очистка формы
function clearForm() {
    if (confirm('Вы уверены, что хотите очистить все поля?')) {
        document.getElementById('fio').value = '';
        document.getElementById('dateOfBirth').value = '';
        document.getElementById('work').value = '';
        document.getElementById('age').value = '';

        // Сброс классов и сообщений
        document.querySelectorAll('input, textarea').forEach(input => {
            input.classList.remove('error', 'valid');
        });

        document.querySelectorAll('.input-error').forEach(error => {
            error.classList.remove('show');
        });

        document.querySelectorAll('.input-success').forEach(success => {
            success.classList.remove('show');
        });

        updateProgress();
    }
}

// Показать ошибку
function showError(element) {
    element.classList.add('show');
}

// Скрыть ошибку
function hideError(element) {
    element.classList.remove('show');
}

// Показать успех
function showSuccess(element) {
    element.classList.add('show');
}

// Скрыть успех
function hideSuccess(element) {
    element.classList.remove('show');
}

// Показать уведомление об успехе
function showSuccessNotification() {
    const notification = document.getElementById('successNotification');
    notification.classList.add('show');

    setTimeout(function() {
        notification.classList.remove('show');
    }, 3000);
}

// Предупреждение при попытке уйти с заполненной формой
let formChanged = false;

document.querySelectorAll('input, textarea').forEach(input => {
    input.addEventListener('input', function() {
        formChanged = true;
    });
});

window.addEventListener('beforeunload', function(e) {
    if (formChanged && document.querySelectorAll('.valid').length < 3) {
        e.preventDefault();
        e.returnValue = 'У вас есть незаполненные поля. Вы уверены, что хотите покинуть страницу?';
    }
});

// Инициализация при загрузке
window.onload = function() {
    updateProgress();
};
