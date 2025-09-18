import { BrowserRouter, Route, Routes } from "react-router-dom";
import Header from "./layout/Header";
import Footer from "./layout/Footer";
import 'bootstrap/dist/css/bootstrap.min.css';
import Home from "./components/Home";
import { Container } from "react-bootstrap";
import Register from "./components/Register";
import Login from "./components/Login";
import { MyUserContext } from "./configs/MyContexts";
import { useEffect, useReducer } from "react";
import MyUserReducer from "./reducers/MyUserReducer.js";
import Exams from "./components/Exams.js";
import ExamsDetail from "./components/ExamDetail.js";
import DetailMaterials from "./components/DetailMaterials.js";
import { authApis, endpoints } from "./configs/Apis.js";
import cookie from 'react-cookies'
import ManagerMaterials from "./components/ManagerMaterials.js";
import AddAndUpdateMaterial from "./components/AddAndUpdateMaterial.js";
import Resuilts from "./components/Resuilts.js";


const App = () => {
 const [user, dispatch] = useReducer(MyUserReducer, null);

 useEffect(() => {
    const loadUser = async () => {
      const token = cookie.load("token");
      if (token) {
        try {
          let res = await authApis().get(endpoints["profile"]);
          dispatch({
            type: "login",
            payload: res.data,
          });
        } catch (err) {
          console.error("Không load được user:", err);
          cookie.remove("token");
        }
      }
    };

    loadUser();
  }, []);

  return (
    <MyUserContext.Provider value={[user, dispatch]}>
      <BrowserRouter>
        <Header />

        <Container>
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/register" element={<Register />} />
            <Route path="/login" element={<Login />} />
            <Route path="/exams" element={<Exams />} />
            <Route path="exams/:examId" element={<ExamsDetail />} />
            <Route path="materials/:id" element={<DetailMaterials />} />
            <Route path="managerMaterials" element={<ManagerMaterials />} />
            <Route path="addAndUpdateMaterial" element={<AddAndUpdateMaterial />} />
            <Route path="resuilts" element={<Resuilts />} />
            <Route path="/materials/edit/:id" element={<AddAndUpdateMaterial />} />
            
          </Routes>
        </Container>

        <Footer />
      </BrowserRouter>
    </MyUserContext.Provider>
  );
}
export default App;