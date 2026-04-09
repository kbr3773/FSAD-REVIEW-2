import { useEffect, useState } from "react";
import API from "../services/api";

function Resources() {

    const [data, setData] = useState([]);

    useEffect(() => {
        API.get("/resources").then(res => setData(res.data));
    }, []);

    return (
        <div>
            <h2>Resources</h2>

            {data.map(r => (
                <div key={r.id}>
                    <h3>{r.title}</h3>
                    <p>{r.description}</p>
                    <small>{r.type}</small>
                </div>
            ))}
        </div>
    );
}

export default Resources;