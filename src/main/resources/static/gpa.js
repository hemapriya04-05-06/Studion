document.addEventListener('DOMContentLoaded', function(){
  const courses = document.getElementById('courses');
  const addBtn = document.querySelector('.addRow');
  const calc = document.getElementById('calc');
  const result = document.getElementById('result');

  function gradeToPoint(g){
    if (!g) return 0;
    g = g.trim().toUpperCase();
    switch(g){
      case 'A+': case 'A': return 4.0;
      case 'A-': return 3.7;
      case 'B+': return 3.3;
      case 'B': return 3.0;
      case 'B-': return 2.7;
      case 'C+': return 2.3;
      case 'C': return 2.0;
      case 'C-': return 1.7;
      case 'D': return 1.0;
      case 'F': return 0.0;
      default: return parseFloat(g) || 0;
    }
  }

  addBtn.addEventListener('click', (e)=>{
    e.preventDefault();
    const row = document.createElement('div');
    row.className='flex gap-2';
    row.innerHTML = '<input class="grade border p-2 rounded w-1/3" placeholder="Grade (A,B...)"> <input class="credit border p-2 rounded w-1/3" placeholder="Credits"> <button class="remove bg-red-200 px-3 rounded">-</button>';
    courses.appendChild(row);
    row.querySelector('.remove').addEventListener('click', ()=> row.remove());
  });

  calc.addEventListener('click', (e)=>{
    e.preventDefault();
    const grades = Array.from(document.querySelectorAll('.grade'));
    const credits = Array.from(document.querySelectorAll('.credit'));
    let totalPoints = 0, totalCredits = 0;
    for (let i=0;i<grades.length;i++){
      const g = grades[i].value;
      const c = parseFloat(credits[i].value) || 0;
      const p = gradeToPoint(g);
      totalPoints += p * c;
      totalCredits += c;
    }
    const gpa = totalCredits ? (totalPoints/totalCredits).toFixed(2) : '0.00';
    result.textContent = 'GPA: ' + gpa;
  });
});
