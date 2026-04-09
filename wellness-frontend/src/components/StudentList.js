import { useEffect, useState } from "react";
import API from "../services/api";

function StudentList() {

    const [students, setStudents] = useState([]);

    useEffect(() => {
        API.get("/students").then(res => setStudents(res.data));
    }, []);

    return (
        <div>
            <h2>All Students</h2>

            {students.map(s => (
                <div key={s.id}>
                    <p>{s.name} | {s.email} | BMI: {(s.weight / (s.height * s.height)).toFixed(2)}</p>
                </div>
            ))}
        </div>
    );
}

export default StudentList;