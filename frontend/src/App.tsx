import './App.css'
import {BrowserRouter, Route, Routes} from "react-router-dom";
import MainPage from "./pages/MainPage.tsx";
import GetPage from "./pages/GetPage.tsx";
import ClearPage from "./pages/ClearPage.tsx";

function App() {

  return (
    <BrowserRouter>
        <Routes>
            <Route element={<MainPage/>} path={"/"}/>
            <Route element={<GetPage/>} path={"/get"}/>
            <Route element={<ClearPage/>} path={"/clear"}/>
        </Routes>
    </BrowserRouter>
  )
}

export default App
