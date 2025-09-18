import { useContext, useState } from "react";
import cookie from "react-cookies";
import { useNavigate, useSearchParams } from "react-router-dom";
import { MyUserContext } from "../configs/MyContexts";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { Alert, Button, Form } from "react-bootstrap";
import MySpinner from "../layout/MySpinner";

const Login = () => {

    const [user, setUser] = useState({ username: "", password: "" });
    const [loading, setLoading] = useState(false);
    const [err, setErr] = useState();
    const nav = useNavigate();
    const [, dispatch] = useContext(MyUserContext);

    const [q] = useSearchParams();

    const validate = () => {
        if (!user.username || !user.password) {
            setErr("Vui lòng nhập username và password!");
            return false;
        }
        return true;

    };


    const login = async (e) => {
        e.preventDefault();
        setErr(null);
        setLoading(true);
        if (!validate()) {
            setLoading(false);
            return;
        }

        try {
            // Login nhận token
            const res = await Apis.post(endpoints.login, { ...user });
            cookie.save("token", res.data.token, { path: "/" }); // lưu cookie

            // Lấy profile bằng authApis
            const u = await authApis().get(endpoints.profile);
            dispatch({ type: "login", payload: u.data });

            const next = q.get("next");
            nav(next || "/");
        } catch (error) {
            setErr(error.response?.data || "Đăng nhập thất bại!");
        } finally {
            setLoading(false);
        }
    };

    return (
        <>
            <h1 className="text-center text-success mt-1">ĐĂNG NHẬP</h1>
            {err && <Alert variant="danger">{err}</Alert>}

            <Form onSubmit={login}>
                <Form.Group className="mb-3">
                    <Form.Label>Tên đăng nhập</Form.Label>
                    <Form.Control
                        type="text"
                        value={user.username}
                        onChange={(e) => setUser({ ...user, username: e.target.value })}
                        required
                    />
                </Form.Group>

                <Form.Group className="mb-3">
                    <Form.Label>Mật khẩu</Form.Label>
                    <Form.Control
                        type="password"
                        value={user.password}
                        onChange={(e) => setUser({ ...user, password: e.target.value })}
                        required
                    />
                </Form.Group>

                {loading ? <MySpinner /> : <Button type="submit">Đăng nhập</Button>}
            </Form>
        </>
    );
};

export default Login;
