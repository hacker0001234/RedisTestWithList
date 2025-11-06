import {useState} from "react";
import axios from "axios";

export default function MainPage() {
   const [message,setMessage] = useState("");

    const add = () => {
        axios.post("api/add", {message}).then((response) => console.log(response.data));
        setMessage("");
    }

    return (
        <>
            <p>{message}</p>
            <input value={message} onChange={(event) => setMessage(event.target.value)}/>
            <button  onClick={add}>add</button>
            <button onClick={()=>window.location.href="/get"}>next</button>
        </>
    );
}