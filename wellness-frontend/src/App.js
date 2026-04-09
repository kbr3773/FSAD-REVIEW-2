import { BrowserRouter, Routes, Route } from "react-router-dom";

import StudentForm from "./components/StudentForm";
import StudentList from "./components/StudentList";
import Challenges from "./pages/Challenges";
import Resources from "./pages/Resources";

function App() {
    return (
        <BrowserRouter>
            <h1>Student Wellness Platform 🚀</h1>

            <Routes>
                <Route path="/" element={<StudentForm />} />
                <Route path="/students" element={<StudentList />} />
                <Route path="/challenges" element={<Challenges />} />
                <Route path="/resources" element={<Resources />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;