// Client-side validation: reduces invalid form submissions before the request
// reaches the server. The server still re-checks the input.

// Login form: username and password must not be empty.
var loginForm = document.getElementById('loginForm');
if (loginForm) {
    loginForm.addEventListener('submit', function (e) {
        var username = document.getElementById('username').value.trim();
        var password = document.getElementById('password').value.trim();
        var errorBox = document.getElementById('loginError');
        if (!username || !password) {
            e.preventDefault();
            errorBox.textContent = 'Please enter both username and password.';
        } else {
            errorBox.textContent = '';
        }
    });
}

// Article form: title, category and body are required.
var articleForm = document.getElementById('articleForm');
if (articleForm) {
    articleForm.addEventListener('submit', function (e) {
        var title = document.getElementById('title').value.trim();
        var categoryId = document.getElementById('categoryId').value;
        var body = document.getElementById('body').value.trim();
        var errorBox = document.getElementById('articleError');
        if (!title || !categoryId || !body) {
            e.preventDefault();
            errorBox.textContent = 'Title, body and a category are all required.';
        } else {
            errorBox.textContent = '';
        }
    });
}

// Category form: name is required.
var categoryForm = document.getElementById('categoryForm');
if (categoryForm) {
    categoryForm.addEventListener('submit', function (e) {
        var name = document.getElementById('categoryName').value.trim();
        var errorBox = document.getElementById('categoryError');
        if (!name) {
            e.preventDefault();
            errorBox.textContent = 'Category name is required.';
        } else {
            errorBox.textContent = '';
        }
    });
}

// Register form: username, password and matching confirmation are required.
var registerForm = document.getElementById('registerForm');
if (registerForm) {
    registerForm.addEventListener('submit', function (e) {
        var username = document.getElementById('username').value.trim();
        var password = document.getElementById('password').value.trim();
        var confirm = document.getElementById('confirm').value.trim();
        var errorBox = document.getElementById('registerError');
        if (!username || !password || !confirm) {
            e.preventDefault();
            errorBox.textContent = 'Please fill in all fields.';
        } else if (password !== confirm) {
            e.preventDefault();
            errorBox.textContent = 'The two passwords do not match.';
        } else {
            errorBox.textContent = '';
        }
    });
}
