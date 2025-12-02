document.addEventListener('DOMContentLoaded', ()=>{

  const openBtns = document.querySelectorAll('.open-btn');
  const closeBtns = document.querySelectorAll('.close-btn');

  openBtns.forEach(btn=>{
    btn.addEventListener('click', ()=>{
      const target = btn.dataset.target;
      document.getElementById(target).classList.add('active');
    });
  });

  closeBtns.forEach(btn=>{
    btn.addEventListener('click', ()=>{
      btn.closest('.form-popup').classList.remove('active');
    });
  });

  // Student registration
  const studentForm = document.getElementById('studentForm').querySelector('form');
  studentForm.addEventListener('submit', e=>{
    e.preventDefault();
    const id = parseInt(document.getElementById('studentID').value);
    if(id < 2413003 || id > 2513802){
      alert('Invalid Student ID. Must be between 2413003 and 2513802.');
      return;
    }
    const password = id + '@natchue';
    const students = JSON.parse(localStorage.getItem('students')||'[]');
    students.push({id,password});
    localStorage.setItem('students',JSON.stringify(students));
    alert('Student registered! Redirecting to Student page...');
    window.location.href = 'stu.html';
  });

  // Doctor registration
  const doctorForm = document.getElementById('doctorForm').querySelector('form');
  doctorForm.addEventListener('submit', e=>{
    e.preventDefault();
    const name = document.getElementById('doctorName').value.trim();
    const email = document.getElementById('doctorEmail').value.trim();
    const pass = document.getElementById('doctorPass').value.trim();
    const doctors = JSON.parse(localStorage.getItem('doctors')||'[]');
    doctors.push({name,email,pass});
    localStorage.setItem('doctors',JSON.stringify(doctors));
    alert('Doctor registered! Redirecting to Doctor page...');
    window.location.href = 'doc.html';
  });

});
