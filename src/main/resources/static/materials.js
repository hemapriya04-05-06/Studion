document.addEventListener('DOMContentLoaded', function(){
  const form = document.getElementById('materialForm');
  const list = document.getElementById('materialsList');

  async function load(){
    list.innerHTML = 'Loading...';
    const res = await fetch('/api/materials');
    const data = await res.json();
    list.innerHTML = '';
    data.forEach(m => {
      const el = document.createElement('div');
      el.className = 'bg-white p-4 rounded shadow';
      el.innerHTML = `<div class="flex justify-between"><h3 class="font-semibold">${m.subject}</h3></div><a class="text-blue-600 mt-2 block" href="${m.fileUrl}" target="_blank">Open Material</a><div class="text-xs text-gray-500 mt-2">${m.uploadedAt || ''}</div>`;
      list.appendChild(el);
    });
  }

  if (form) {
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const subject = document.getElementById('subject').value;
      const fileUrl = document.getElementById('fileUrl').value;
      await fetch('/api/materials', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({subject,fileUrl})});
      form.reset();
      load();
    });
  }

  load();
});
