import Header from "./layout/Header";
import Footer from "./layout/Footer";
import 'bootstrap/dist/css/bootstrap.min.css';
import Home from "./components/Home";
import { Container } from "react-bootstrap";
import Register from "./components/Register";
import Login from "./components/Login";
import Class from "./components/JoinClass.js"; 
import { MyUserContext } from "./configs/MyContexts";
import { useEffect, useReducer } from "react";
import MyUserReducer from "./reducers/MyUserReducer.js";
import cookie from "react-cookies";
import { endpoints, authApis } from "./configs/Apis";
import MyClasses from "./components/MyClasses";
import ChatBox from "./components/ChatBox";
import PaymentResult from "./components/PaymentResult";
import Exams from "./components/Exams.js";
import ExamsDetail from "./components/ExamDetail.js";
import DetailMaterials from "./components/DetailMaterials.js";
import ManagerMaterials from "./components/ManagerMaterials.js";
import AddAndUpdateMaterial from "./components/AddAndUpdateMaterial.js";
import Resuilts from "./components/Resuilts.js";
import { BrowserRouter, Route, Routes, useParams } from "react-router-dom";

const ChatPage = () => {
    const { classroomId } = useParams();
    const classroom = { id: classroomId, name: `Lớp ${classroomId}` };
    return <ChatBox classroom={classroom} />;
};

const App = () => {
  const [user, dispatch] = useReducer(MyUserReducer, null);

  // Khi reload app → lấy lại user từ token
  useEffect(() => {
    const token = cookie.load("token");
    console.log("TOKEN khi reload:", token);

    if (!token) {
      dispatch({ type: "logout" });
      return;
    }

    authApis().get(endpoints.profile)
      .then(res => {
        dispatch({ type: "login", payload: res.data });
      })
      .catch(err => {
        console.error("Lỗi load profile:", err);
        dispatch({ type: "logout" });
      });
  }, []);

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
            <Route path="/class" element={<Class />} /> 
            <Route path="/myclass" element={<MyClasses />} />
            <Route path="/chat/:classroomId" element={<ChatPage />} />
            <Route path="/enrollment-payment/result" element={<PaymentResult />} />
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
};

export default App;
