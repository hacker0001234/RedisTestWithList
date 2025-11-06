import {useState} from "react";
import axios from "axios";

export default function GetPage() {
    const [data, setData] = useState([]);

    const get = () => {
        axios.post("/api/get").then((response) => setData(response.data));
    }

    return (
        <>
            <button onClick={get}>get</button>
            {data.map((obj) => (
                <p>{obj}</p>
            ))}
            <button onClick={() => window.location.href="/"}>prev</button>
            <button onClick={() => window.location.href="/clear"}>next</button>
        </>
    );
}