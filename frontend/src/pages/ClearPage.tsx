import axios from "axios";

export default function ClearPage(){

    const clear = () =>{
        axios.post("/api/clear");
    }
    return(
        <>
            <button onClick={clear}>clear</button>
            <button onClick={() => window.location.href="/get"}>prev</button>
        </>
    );
}