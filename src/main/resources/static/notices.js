document.addEventListener('DOMContentLoaded', function(){
  const list = document.getElementById('noticesList');
  const form = document.getElementById('createNotice');

  async function load() {
    list.innerHTML = 'Loading...';
    const res = await fetch('/api/notices');
    const data = await res.json();
    list.innerHTML = '';
    data.forEach(n => {
      const el = document.createElement('div');
      el.className = 'bg-white p-4 rounded shadow';
      el.innerHTML = `<div class="flex justify-between"><h3 class="font-semibold">${n.title}</h3><button data-id="${n.id}" class="delete text-red-600">Delete</button></div><p class="text-sm mt-2">${n.description}</p><div class="text-xs text-gray-500 mt-2">${n.createdAt || ''}</div>`;
      list.appendChild(el);
    });
    document.querySelectorAll('.delete').forEach(btn => btn.addEventListener('click', async (e) => {
      const id = e.target.getAttribute('data-id');
      await fetch('/api/notices/' + id, {method:'DELETE'});
      load();
    }));
  }

  if (form) {
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const title = document.getElementById('title').value;
      const description = document.getElementById('description').value;
      await fetch('/api/notices', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({title,description})});
      form.reset();
      load();
    });
  }

  load();
});
