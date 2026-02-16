// auth.js - handles login and register
document.addEventListener('DOMContentLoaded', function(){
  const loginForm = document.getElementById('loginForm');
  const registerForm = document.getElementById('registerForm');

  if (loginForm) {
    loginForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const email = document.getElementById('email').value;
      const password = document.getElementById('password').value;
      try {
        const res = await fetch('/api/auth/login', {
          method: 'POST', headers: {'Content-Type':'application/json'},
          body: JSON.stringify({email,password})
        });
        if (!res.ok) throw new Error('Login failed');
        const user = await res.json();
        localStorage.setItem('scap_user_id', user.id);
        window.location.href = 'dashboard.html';
      } catch (err) { alert(err.message); }
    });
  }

  if (registerForm) {
    registerForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const name = document.getElementById('name').value;
      const email = document.getElementById('email').value;
      const password = document.getElementById('password').value;
      try {
        const res = await fetch('/api/auth/register', {
          method: 'POST', headers: {'Content-Type':'application/json'},
          body: JSON.stringify({name,email,password})
        });
        if (!res.ok) {
          const err = await res.json(); throw new Error(err.error || 'Register failed');
        }
        const user = await res.json();
        localStorage.setItem('scap_user_id', user.id);
        window.location.href = 'dashboard.html';
      } catch (err) { alert(err.message); }
    });
  }
});
