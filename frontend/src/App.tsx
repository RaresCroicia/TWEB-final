import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { Navbar } from './components/Navbar';
import { Login } from './pages/Login';
import { Register } from './pages/Register';
import { Subjects } from './pages/Subjects';
import { Users } from './pages/Users';
import { MySubjects } from './pages/MySubjects';
import { Home } from './pages/Home';
import { Feedback } from './pages/Feedback';

function App() {
  return (
    <Router>
      <div className="min-h-screen bg-gray-100">
        <Navbar />
        <main className="container mx-auto px-4 py-8">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />
            <Route path="/subjects" element={<Subjects />} />
            <Route path="/users" element={<Users />} />
            <Route path="/my-subjects" element={<MySubjects />} />
            <Route path="/feedback" element={<Feedback />} />
            <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
