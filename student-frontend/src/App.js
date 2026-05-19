import React, { useState, useEffect } from 'react';

function App() {
  const [students, setStudents] = useState([]);
  const [formData, setFormData] = useState({ name: '', age: '', email: '' });
  const [errors, setErrors] = useState({});
  const [search, setSearch] = useState('');

  const API_URL = "http://localhost:8080/api/students";

  useEffect(() => { fetchStudents(); }, []);

  const fetchStudents = async () => {
    const res = await fetch(API_URL);
    const data = await res.json();
    setStudents(data);
  };

  const [searchType, setSearchType] = useState('name');

  // Оновлений handleSearch
  const handleSearch = async () => {
    const res = await fetch(`${API_URL}/search?data=${search}&type=${searchType}`);
    const data = await res.json();
    setStudents(data);
  };

  // Оновлений handleSubmit
  const handleSubmit = async (e) => {
    e.preventDefault();
    const method = isEditing ? 'PUT' : 'POST';
    const url = isEditing ? `${API_URL}/${currentId}` : API_URL;

    const res = await fetch(url, {
      method: method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(formData)
    });

    if (!res.ok) {
      const errData = await res.json();
      setErrors(errData);
    } else {
      setFormData({ name: '', age: '', email: '' });
      setErrors({});
      setIsEditing(false);
      fetchStudents();
    }
  };

  const deleteStudent = async (id) => {
    await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
    fetchStudents();
  };

  const [isEditing, setIsEditing] = useState(false);
  const [currentId, setCurrentId] = useState(null);

// Функція для переходу в режим редагування
  const handleEditClick = (student) => {
    setFormData({ name: student.name, age: student.age, email: student.email });
    setCurrentId(student.id);
    setIsEditing(true);
  };




  return (
      <div className="container" style={{ padding: '20px' }}>
        <h1>Список студентів</h1>

        <div style={{ marginBottom: '20px' }}>
          <select value={searchType} onChange={(e) => setSearchType(e.target.value)}>
            <option value="name">Ім'я</option>
            <option value="email">Email</option>
            <option value="age">Вік</option>
          </select>
          <input type="text" placeholder="Пошук" value={search} onChange={(e) => setSearch(e.target.value)} />
          <button onClick={handleSearch}>Search</button>
          <button onClick={() => {setSearch(''); fetchStudents();}}>Reset</button>
        </div>

        <form onSubmit={handleSubmit} style={{ marginBottom: '30px' }}>
          <input type="text" placeholder="Name" value={formData.name} onChange={(e) => setFormData({...formData, name: e.target.value})} />
          {errors.name && <p style={{ color: 'red' }}>{errors.name}</p>}

          <input type="number" placeholder="Age" value={formData.age} onChange={(e) => setFormData({...formData, age: e.target.value})} />
          {errors.age && <p style={{ color: 'red' }}>{errors.age}</p>}

          <input type="email" placeholder="Email" value={formData.email} onChange={(e) => setFormData({...formData, email: e.target.value})} />
          {errors.email && <p style={{ color: 'red' }}>{errors.email}</p>}


          <button type="submit">Додати</button>
        </form>

        <div className="table-container">
        <table className="custom-table" >
          <thead>
          <tr><th>ID</th><th>Ім'я</th><th>Вік</th><th>Email</th><th>Дії</th></tr>
          </thead>
          <tbody>
          {students.map(s => (
              <tr key={s.id}>
                <td>{s.id}</td><td>{s.name}</td><td>{s.age}</td><td>{s.email}</td>
                <td className="action-cell">
                  <button className="edit-btn" onClick={() => handleEditClick(s)}>Edit</button>
                  <button className="delete-btn" onClick={() => deleteStudent(s.id)}>Видалити</button>
                </td>
              </tr>
          ))}
          </tbody>
        </table>
        </div>
      </div>
  );
}

export default App;
