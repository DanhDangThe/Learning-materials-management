import { useContext, useState } from 'react';
import cookie from 'react-cookies'
import { useNavigate, useSearchParams } from 'react-router-dom';
import { MyUserContext } from '../configs/MyContexts';
import Apis, { authApis, endpoints } from '../configs/Apis';
import { Alert, Button, Form } from 'react-bootstrap';
import MySpinner from '../layout/MySpinner';

const Login = () => {
    const info = [{
        title: "Tên đăng nhập",
        field: "username",
        type: "text"
    }, {
        title: "Mật khẩu",
        field: "password",
        type: "password"
    }];

    // Khởi tạo giá trị mặc định cho user
    const [user, setUser] = useState({ username: '', password: '' });
    const [loading, setLoading] = useState(false);
    const [err, setErr] = useState();
    const nav = useNavigate();
    const [,dispatch] = useContext(MyUserContext);
    const [q] = useSearchParams();

    // Sửa validate để kiểm tra cả undefined và rỗng
    const validate = () => {
        if (!user.username || !user.password) {
            setErr("Vui lòng nhập username và password!");
            return false;
        }
        return true;
    }

    // Bổ sung bắt lỗi và trạng thái loading
    const login = async (e) => {
        e.preventDefault();
        setErr(null);
        setLoading(true);
        if (validate()) {
            try {
                let res = await Apis.post(endpoints['login'], { ...user });
                cookie.save('token', res.data.token);

                const u = await authApis().get(endpoints['profile']);
                dispatch({
                    "type": "login",
                    "payload": u.data
                });

                let next = q.get('next')
                nav(next === null ? "/" : next);
            } catch (error) {
                setErr(error.response?.data || "Đăng nhập thất bại!");
            } finally {
                setLoading(false);
            }
        } else {
            setLoading(false);
        }
    }

    return (
        <>
            <h1 className="text-center text-success mt-1">ĐĂNG NHẬP</h1>

            {err && <Alert variant="danger" className="mt-2">{err}</Alert>}

            <Form onSubmit={login}>
                {info.map(i => (
                    <Form.Group key={i.field} className="mb-3" controlId={i.field}>
                        <Form.Label>{i.title}</Form.Label>
                        <Form.Control
                            value={user[i.field]}
                            onChange={e => setUser({ ...user, [i.field]: e.target.value })}
                            type={i.type}
                            placeholder={i.title}
                            required
                        />
                    </Form.Group>
                ))}

                {loading ? <MySpinner /> :
                    <Form.Group className="mb-3" controlId="exampleForm.ControlInput1">
                        <Button variant="success" type="submit">Đăng nhập</Button>
                    </Form.Group>
                }
            </Form>
        </>
    );
}
export default Login;