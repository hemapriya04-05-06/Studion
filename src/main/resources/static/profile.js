document.addEventListener('DOMContentLoaded', function(){
  const form = document.getElementById('profileForm');
  const userId = localStorage.getItem('scap_user_id');
  if (!userId) { alert('Please login'); window.location.href='login.html'; }

  async function load(){
    const res = await fetch('/api/users/' + userId);
    if (!res.ok) { alert('Cannot load profile'); return; }
    const u = await res.json();
    document.getElementById('name').value = u.name || '';
    document.getElementById('email').value = u.email || '';
  }

  form.addEventListener('submit', async (e)=>{
    e.preventDefault();
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const res = await fetch('/api/users/' + userId, {method:'PUT', headers:{'Content-Type':'application/json'}, body:JSON.stringify({name,email})});
    if (res.ok) { alert('Saved'); } else { alert('Save failed'); }
  });

  load();
});
