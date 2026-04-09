import { useEffect, useState } from "react";
import API from "../services/api";

function Challenges() {

    const [data, setData] = useState([]);

    useEffect(() => {
        API.get("/challenges").then(res => setData(res.data));
    }, []);

    return (
        <div>
            <h2>Challenges</h2>

            {data.map(c => (
                <div key={c.id}>
                    <h3>{c.title}</h3>
                    <p>{c.description}</p>
                </div>
            ))}
        </div>
    );
}

export default Challenges;