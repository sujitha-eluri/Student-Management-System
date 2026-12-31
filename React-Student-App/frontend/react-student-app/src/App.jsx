import React, {useEffect,useState,createContext,useContext,useRef} from 'react';
import axios from 'axios';
import {Routes,Route,Link,useParams} from 'react-router-dom';
const API='http://localhost:8081/students';
function Header(){return <header><h1>Student Management</h1><nav><Link to="/">Home</Link> · <Link to="/students">Students</Link> · <Link to="/about">About</Link></nav></header>}
function Footer(){return <footer>Wipro TalentNext – Student Management Lab</footer>}
function StudentCard({student}){return <article><b>{student.studentName}</b><p>{student.department} · {student.marks} marks</p><small>{student.email}</small></article>}
function StudentDetails(){const {id}=useParams();return <p>Student detail route selected: {id}. Connect this route to GET /students/{id}.</p>}
function StudentList(){const [students,setStudents]=useState([]),[error,setError]=useState(''),[loading,setLoading]=useState(true);
 useEffect(()=>{axios.get(API).then(r=>setStudents(r.data)).catch(()=>setError('API unavailable. Start the Spring Boot service.')).finally(()=>setLoading(false));},[]);
 return <section><h2>Students</h2>{loading&&<p>Loading...</p>}{error&&<p role="alert">{error}</p>}{students.map(s=><StudentCard key={s.studentId} student={s}/>)}</section>}
function Registration(){const [form,setForm]=useState({studentName:'',department:'',email:'',marks:0}),[message,setMessage]=useState('');
 const submit=async e=>{e.preventDefault();try{await axios.post(API,form);setMessage('Student registered. Refresh the list to view.');}catch{setMessage('Could not register. Check that the backend is running.');}};
 return <form onSubmit={submit}><h2>Register Student</h2>{Object.keys(form).map(k=><label key={k}>{k}<input required value={form[k]} type={k==='marks'?'number':'text'} onChange={e=>setForm({...form,[k]:e.target.value})}/></label>)}<button>Submit</button><p>{message}</p></form>}
function Home(){return <><h2>Welcome</h2><p>Student records and registration demo.</p></>}
function About(){return <p>React frontend practice application.</p>}
export default function App(){return <><Header/><main><Routes><Route path="/" element={<Home/>}/><Route path="/students" element={<StudentList/>}/><Route path="/students/:id" element={<StudentDetails/>}/><Route path="/register" element={<Registration/>}/><Route path="/about" element={<About/>}/></Routes><Link to="/register">Register a student</Link></main><Footer/></>}
