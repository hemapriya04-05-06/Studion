document.addEventListener('DOMContentLoaded', function(){
  const form = document.getElementById('complaintForm');
  const list = document.getElementById('complaintsList');

  const userId = localStorage.getItem('scap_user_id');
  if (!userId) { alert('Please login'); window.location.href = 'login.html'; }

  async function load(){
    list.innerHTML = 'Loading...';
    const res = await fetch('/api/complaints/user/' + userId);
    const data = await res.json();
    list.innerHTML = '';
    data.forEach(c => {
      const el = document.createElement('div');
      el.className = 'bg-white p-4 rounded shadow';
      el.innerHTML = `<h3 class="font-semibold">${c.title}</h3><p class="text-sm mt-2">${c.description}</p><div class="text-xs text-gray-500 mt-2">Status: ${c.status}</div>`;
      list.appendChild(el);
    });
  }

  if (form) {
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const title = document.getElementById('title').value;
      const description = document.getElementById('description').value;
      await fetch('/api/complaints', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({title,description,user:{id:parseInt(userId)}})});
      form.reset();
      load();
    });
  }

  load();
});
