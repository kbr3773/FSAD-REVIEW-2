import { useState } from "react";
import API from "../services/api";

function StudentForm() {

    const [data, setData] = useState({
        name: "",
        email: "",
        age: "",
        height: "",
        weight: "",
        goal: "",
        dietType: ""
    });

    const handleChange = (e) => {
        setData({ ...data, [e.target.name]: e.target.value });
    };

    const submit = async (e) => {
        e.preventDefault();
        await API.post("/students", data);
        alert("Student Registered ✅");
    };

    return (
        <div>
            <h2>Student Signup</h2>

            <form onSubmit={submit}>
                <input name="name" placeholder="Name" onChange={handleChange} /><br />
                <input name="email" placeholder="Email" onChange={handleChange} /><br />
                <input name="age" placeholder="Age" onChange={handleChange} /><br />
                <input name="height" placeholder="Height (m)" onChange={handleChange} /><br />
                <input name="weight" placeholder="Weight (kg)" onChange={handleChange} /><br />
                <input name="goal" placeholder="Goal" onChange={handleChange} /><br />
                <input name="dietType" placeholder="Diet Type" onChange={handleChange} /><br />

                <button type="submit">Register</button>
            </form>
        </div>
    );
}

export default StudentForm;